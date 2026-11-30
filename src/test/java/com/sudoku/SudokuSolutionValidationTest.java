package com.sudoku;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import com.sudoku.engine.SudokuBoard;
import com.sudoku.engine.SudokuSolver;
import com.sudoku.model.SudokuResult;
import static com.sudoku.model.SudokuResult.SOLVED;

public class SudokuSolutionValidationTest {

    private SudokuBoard board;

    @Before
    public void createEmptyBoard() {
        board = new SudokuBoard();
    }

    // 1. Chaque case contient une valeur comprise entre 1 et 9

    @Test
    public void shouldRejectCompletedGridContainingZero() {
        fillWithValidSolution(board);
        board.setValue(0, 0, 0);

        assertFalse(isCompleteValidSudoku(board));
    }

    @Test
    public void shouldRejectCompletedGridContainingValueAboveNine() {
        fillWithValidSolution(board);

        assertThrows(
                IllegalArgumentException.class,
                () -> board.setValue(0, 0, 10)
        );
    }
    

    // 2. Chaque ligne contient exactement une fois les valeurs de 1 à 9

    @Test
    public void shouldAcceptGridWithEveryValueInEveryRow() {
        fillWithValidSolution(board);

        assertTrue(hasExpectedValuesInAllRows(board));
        assertTrue(isCompleteValidSudoku(board));
    }

    @Test
    public void shouldRejectGridWithDuplicateValueInOneRow() {
        fillWithValidSolution(board);
        board.setValue(8, 0, board.getValue(0, 0));

        assertFalse(hasExpectedValuesInAllRows(board));
        assertFalse(isCompleteValidSudoku(board));
    }

    // 3. Chaque colonne contient exactement une fois les valeurs de 1 à 9

    @Test
    public void shouldAcceptGridWithEveryValueInEveryColumn() {
        fillWithValidSolution(board);

        assertTrue(hasExpectedValuesInAllColumns(board));
        assertTrue(isCompleteValidSudoku(board));
    }

    @Test
    public void shouldRejectGridWithDuplicateValueInOneColumn() {
        fillWithValidSolution(board);
        board.setValue(0, 8, board.getValue(0, 0));

        assertFalse(hasExpectedValuesInAllColumns(board));
        assertFalse(isCompleteValidSudoku(board));
    }

    // 4. Chaque bloc 3 × 3 contient exactement une fois les valeurs de 1 à 9

    @Test
    public void shouldAcceptGridWithEveryValueInEveryBlock() {
        fillWithValidSolution(board);

        assertTrue(hasExpectedValuesInAllBlocks(board));
        assertTrue(isCompleteValidSudoku(board));
    }

    @Test
    public void shouldRejectGridWithDuplicateValueInOneBlock() {
        fillWithValidSolution(board);
        board.setValue(2, 0, board.getValue(0, 0));

        assertFalse(hasExpectedValuesInAllBlocks(board));
        assertFalse(isCompleteValidSudoku(board));
    }

    // 5. Chaque valeur préremplie reste identique après résolution

    @Test
    public void shouldPreserveEveryPrefilledValueDuringResolution() {
        SudokuBoard input = DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty();
        int[][] originalValues = snapshotBoard(input);

        SudokuResult result = new SudokuSolver().resolveSudoku(input);

        assertEquals(SOLVED, result);
        assertPrefilledValuesRemainIdentical(originalValues, input);
    }

    @Test
    public void shouldNotReportSolvedForAnIncompleteGrid() {
        fillWithValidSolution(board);
        board.setValue(1, 0, board.getValue(0, 0));

        SudokuResult result = new SudokuSolver().resolveSudoku(board);

        assertFalse(result == SOLVED);
    }

    // Méthodes auxiliaires de validation

    private boolean isCompleteValidSudoku(SudokuBoard sudokuBoard) {
        return hasExpectedValuesInAllRows(sudokuBoard)
                && hasExpectedValuesInAllColumns(sudokuBoard)
                && hasExpectedValuesInAllBlocks(sudokuBoard);
    }

    private boolean hasExpectedValuesInAllRows(SudokuBoard sudokuBoard) {
        for (int row = 0; row < 9; row++) {
            Set<Integer> values = new HashSet<>();
            for (int column = 0; column < 9; column++) {
                values.add(sudokuBoard.getValue(column, row));
            }
            if (!values.equals(expectedValues())) {
                return false;
            }
        }
        return true;
    }

    private boolean hasExpectedValuesInAllColumns(SudokuBoard sudokuBoard) {
        for (int column = 0; column < 9; column++) {
            Set<Integer> values = new HashSet<>();
            for (int row = 0; row < 9; row++) {
                values.add(sudokuBoard.getValue(column, row));
            }
            if (!values.equals(expectedValues())) {
                return false;
            }
        }
        return true;
    }

    private boolean hasExpectedValuesInAllBlocks(SudokuBoard sudokuBoard) {
        for (int blockRow = 0; blockRow < 3; blockRow++) {
            for (int blockColumn = 0; blockColumn < 3; blockColumn++) {
                Set<Integer> values = new HashSet<>();
                for (int row = blockRow * 3; row < blockRow * 3 + 3; row++) {
                    for (int column = blockColumn * 3; column < blockColumn * 3 + 3; column++) {
                        values.add(sudokuBoard.getValue(column, row));
                    }
                }
                if (!values.equals(expectedValues())) {
                    return false;
                }
            }
        }
        return true;
    }

    private Set<Integer> expectedValues() {
        Set<Integer> values = new HashSet<>();
        for (int value = 1; value <= 9; value++) {
            values.add(value);
        }
        return values;
    }

    private void fillWithValidSolution(SudokuBoard sudokuBoard) {
        int[][] solution = {
                {5, 3, 4, 6, 7, 8, 9, 1, 2},
                {6, 7, 2, 1, 9, 5, 3, 4, 8},
                {1, 9, 8, 3, 4, 2, 5, 6, 7},
                {8, 5, 9, 7, 6, 1, 4, 2, 3},
                {4, 2, 6, 8, 5, 3, 7, 9, 1},
                {7, 1, 3, 9, 2, 4, 8, 5, 6},
                {9, 6, 1, 5, 3, 7, 2, 8, 4},
                {2, 8, 7, 4, 1, 9, 6, 3, 5},
                {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                sudokuBoard.setValue(column, row, solution[row][column]);
            }
        }
    }

    private int[][] snapshotBoard(SudokuBoard sudokuBoard) {
        int[][] snapshot = new int[9][9];
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                snapshot[row][column] = sudokuBoard.getValue(column, row);
            }
        }
        return snapshot;
    }

    private void assertPrefilledValuesRemainIdentical(int[][] originalValues, SudokuBoard resolvedBoard) {
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                if (originalValues[row][column] != 0) {
                    assertEquals(
                            "Case préremplie modifiée en (colonne=" + column + ", ligne=" + row + ")",
                            originalValues[row][column],
                            resolvedBoard.getValue(column, row)
                    );
                }
            }
        }
    }
}
