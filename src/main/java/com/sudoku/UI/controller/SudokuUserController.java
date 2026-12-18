package com.sudoku.UI.controller;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static com.sudoku.UI.UserInterface.printConfirmation;
import static com.sudoku.UI.UserInterface.printErrorMessage;
import static com.sudoku.UI.UserInterface.printMainMenu;
import static com.sudoku.UI.UserInterface.printPrompt;
import static com.sudoku.UI.UserInterface.printShortMenu;
import static com.sudoku.UI.UserInterface.printSudokuBoard;
import com.sudoku.engine.SudokuBoard;
import com.sudoku.model.PromptType;
import static com.sudoku.model.PromptType.CONFIRM;
import static com.sudoku.model.PromptType.NAME;

public class SudokuUserController implements UserController {
    private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8.name());

    @Override
    public String enterData(PromptType promptType) {
        if (promptType == NAME) printMainMenu();
        printPrompt(promptType);
        return scanner.next();
    }

    @Override
    public boolean confirmGameResult() {
        boolean errorConfirmed = false;
        char keyboardCharacter = ' ';
        while (!errorConfirmed) {
            printShortMenu();
            printConfirmation();
            keyboardCharacter = scanner.next().charAt(0);
            if (keyboardCharacter == 'y' || keyboardCharacter == 'n') {
                errorConfirmed = true;
            } else {
                printErrorMessage();
            }
        }
        return keyboardCharacter == 'y';
    }

    @Override
    public SudokuBoard putValuesOnSudokuBoard() {
        String confirm = "";
        SudokuBoard sudokuBoard = new SudokuBoard();
        while (!"sudoku".equals(confirm)) {
            scanner.nextLine();
            sudokuBoard.setValue(UserDialogs.getCellValue(scanner));
            printSudokuBoard(sudokuBoard);
            confirm = enterData(CONFIRM).toLowerCase(java.util.Locale.ROOT);
            if ("x".equals(confirm)) {
                sudokuBoard.setForceExit(true);
                break;
            }
        }
        return sudokuBoard;
    }
}
