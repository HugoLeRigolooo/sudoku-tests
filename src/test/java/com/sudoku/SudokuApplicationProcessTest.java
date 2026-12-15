package com.sudoku;

import com.sudoku.engine.SudokuBoard;
import org.junit.Ignore;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class SudokuApplicationProcessTest {
    // run SudokuApplication dans un processus séparé pour tester la gestion des entrées dans le terminal
    
    @Test
    public void shouldAcceptValidCoordinateAndZeroToClearTheCell() throws Exception {
        ProcessResult result = runApplication("Alice\n234\ncontinue\n230\nx\nn\n");

        assertEquals(0, result.exitCode);
        assertTrue(result.output.contains("Thanks for playing Alice"));
        assertEquals(1, countOccurrences(result.output, "| 4,"));
        assertTrue(result.errorOutput.isEmpty());
    }
    
    @Test
    public void shouldRetryMalformedInputAndExitNormally() throws Exception {
        ProcessResult result = runApplication("Alice\n12\n1234\nx23\n000\nx\nn\n");

        assertEquals(0, result.exitCode);
        assertTrue(result.output.contains("Thanks for playing Alice"));
        assertFalse(result.output.contains("SOLVED SUDOKU"));
        assertEquals(3, countOccurrences(result.errorOutput, "You put invalid symbol."));
    }

    @Test
    public void shouldStartNewGameAfterYesAndQuitAfterNo() throws Exception {
        ProcessResult result = runApplication("Alice\n000\nx\ny\nBob\n000\nx\nn\n");

        assertEquals(0, result.exitCode);
        assertEquals(2, countOccurrences(result.output, "Type player name and press ENTER"));
        assertEquals(2, countOccurrences(result.output, "Are you sure You want to END current GAME"));
        assertTrue(result.output.contains("Thanks for playing Alice"));
        assertTrue(result.output.contains("Thanks for playing Bob"));
        assertTrue(result.errorOutput.isEmpty());
    }

    @Test
    public void shouldRejectArbitraryAnswersBeforeQuitting() throws Exception {
        ProcessResult result = runApplication("Alice\n000\nx\nrandom\nmaybe\nn\n");

        assertEquals(0, result.exitCode);
        assertEquals(3, countOccurrences(result.output, "Are you sure You want to END current GAME"));
        assertEquals(2, countOccurrences(result.errorOutput, "You put invalid symbol."));
        assertTrue(result.output.contains("Thanks for playing Alice"));
    }

    @Test
    public void shouldCompleteSolveScenarioAndDisplayMainMessages() throws Exception {
        SudokuBoard solvableBoard = DataFixture.createSimpleSudokuBoard();

        ProcessResult result = runApplication(inputForBoard(solvableBoard));

        assertEquals(0, result.exitCode);
        assertTrue(result.output.contains("WELCOME IN SUDOKU SOLVER"));
        assertTrue(result.output.contains("Type player name and press ENTER"));
        assertTrue(result.output.contains("Type value (rcv)"));
        assertTrue(result.output.contains("Type 'sudoku' to solve SUDOKU"));
        assertTrue(result.output.contains("SOLVED SUDOKU"));
        assertFalse(result.output.contains("UNSOLVED SUDOKU"));
        assertTrue(result.output.contains("SHORT GAME MENU"));
        assertTrue(result.output.contains("Are you sure You want to END current GAME"));
        assertTrue(result.output.contains("Thanks for playing Alice"));
        assertTrue(result.errorOutput.isEmpty());
    }

    @Test
    public void shouldDisplayUnsolvedResultWhenTheEnteredGridHasDuplicates() throws Exception {
        String input = "Alice\n009\ncontinue\n019\nsudoku\nn\n";

        ProcessResult result = runApplication(input);

        assertEquals(0, result.exitCode);
        assertTrue(result.output.contains("UNSOLVED SUDOKU"));
        assertTrue(result.errorOutput.isEmpty());
    }

    // méthode privée pour générer l'entrée simulée pour le processus SudokuApplication
    private String inputForBoard(SudokuBoard board) {
        StringBuilder input = new StringBuilder("Alice\n");
        int lastFilledRow = -1;
        int lastFilledColumn = -1;

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (board.getValue(column, row) != 0) {
                    lastFilledRow = row;
                    lastFilledColumn = column;
                }
            }
        }

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                int value = board.getValue(column, row);
                if (value != 0) {
                    input.append(row).append(column).append(value).append('\n');
                    input.append(row == lastFilledRow && column == lastFilledColumn
                            ? "sudoku\n"
                            : "continue\n");
                }
            }
        }
        input.append("n\n");
        return input.toString();
    }



    private ProcessResult runApplication(String scriptedInput) throws Exception {
        Process process = new ProcessBuilder(
                javaExecutable(),
                "-cp",
                applicationClasspath(),
                SudokuApplication.class.getName()
        ).start();
        FutureTask<String> outputTask = new FutureTask<>(() -> readFully(process.getInputStream()));
        FutureTask<String> errorOutputTask = new FutureTask<>(() -> readFully(process.getErrorStream()));
        new Thread(outputTask).start();
        new Thread(errorOutputTask).start();

        try (OutputStreamWriter input = new OutputStreamWriter(
                process.getOutputStream(), StandardCharsets.UTF_8)) {
            input.write(scriptedInput);
        }

        if (!process.waitFor(10, TimeUnit.SECONDS)) {
            process.destroyForcibly();
            fail("SudokuApplication did not exit after the scripted input.");
        }

        return new ProcessResult(
                process.exitValue(),
                outputTask.get(),
                errorOutputTask.get()
        );
    }

    private String javaExecutable() {
        String executable = System.getProperty("os.name").toLowerCase().contains("win")
                ? "java.exe"
                : "java";
        return new File(new File(System.getProperty("java.home"), "bin"), executable).getAbsolutePath();
    }

    private String applicationClasspath() throws URISyntaxException {
        String testClasses = new File(getClass().getProtectionDomain()
                .getCodeSource().getLocation().toURI()).getAbsolutePath();
        String applicationClasses = new File(SudokuApplication.class.getProtectionDomain()
                .getCodeSource().getLocation().toURI()).getAbsolutePath();
        return testClasses + File.pathSeparator + applicationClasses;
    }

    private String readFully(InputStream input) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = input.read(buffer)) != -1) {
            output.write(buffer, 0, bytesRead);
        }
        return new String(output.toByteArray(), StandardCharsets.UTF_8);
    }

    private int countOccurrences(String text, String value) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(value, index)) >= 0) {
            count++;
            index += value.length();
        }
        return count;
    }

    private static class ProcessResult {
        private final int exitCode;
        private final String output;
        private final String errorOutput;

        private ProcessResult(int exitCode, String output, String errorOutput) {
            this.exitCode = exitCode;
            this.output = output;
            this.errorOutput = errorOutput;
        }
    }
}
