package com.sudoku;

import com.sudoku.engine.SudokuBoard;
import org.junit.Test;

import static com.sudoku.DataFixture.createSimpleSudokuBoard;
import static com.sudoku.UI.UserInterface.printSudokuBoard;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SudokuRulesTest {
    @Test
    public void shouldValidateDuplicateNumbersInBoxOfSudokuBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(1, 3, 9);
        sudokuBoard.setValue(2, 4, 9);
        printSudokuBoard(sudokuBoard);

        boolean isSudokuBoardValid = sudokuBoard.isSudokuBoardValid(sudokuBoard);

        assertFalse(isSudokuBoardValid);
    }

    @Test
    public void shouldValidateDuplicateNumbersInRowOfSudokuBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(1, 4, 9);
        sudokuBoard.setValue(7, 4, 9);
        printSudokuBoard(sudokuBoard);

        boolean isSudokuBoardValid = sudokuBoard.isSudokuBoardValid(sudokuBoard);

        assertFalse(isSudokuBoardValid);
    }

    @Test
    public void shouldValidateDuplicateNumbersInColumnOfSudokuBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(4, 0, 9);
        sudokuBoard.setValue(4, 4, 9);
        printSudokuBoard(sudokuBoard);

        boolean isSudokuBoardValid = sudokuBoard.isSudokuBoardValid(sudokuBoard);

        assertFalse(isSudokuBoardValid);
    }

    @Test
    public void shouldValidateSudokuBoardWithoutAnyDuplicates() {
        SudokuBoard sudokuBoard = createSimpleSudokuBoard();
        printSudokuBoard(sudokuBoard);

        boolean isSudokuBoardValid = sudokuBoard.isSudokuBoardValid(sudokuBoard);

        assertTrue(isSudokuBoardValid);
    }

    @Test
    public void shouldValidatePlacedValue() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(3, 3, 9);

        boolean isValidNumberPlacedInSameBox = sudokuBoard.canPlacedValue(4, 5, 9);
        boolean isValidNumberPlacedInSameRow = sudokuBoard.canPlacedValue(0, 3, 9);
        boolean isValidNumberPlacedInSameColumn = sudokuBoard.canPlacedValue(3, 6, 9);
        boolean isValidNumberPlacedInOtherBoxRowColumn = sudokuBoard.canPlacedValue(2, 2, 9);
        boolean isValidNumberPlaced = sudokuBoard.canPlacedValue(4, 3, 8);

        assertFalse(isValidNumberPlacedInSameBox);
        assertFalse(isValidNumberPlacedInSameRow);
        assertFalse(isValidNumberPlacedInSameColumn);
        assertTrue(isValidNumberPlacedInOtherBoxRowColumn);
        assertTrue(isValidNumberPlaced);
    }

    @Test
    public void shouldRejectValueWithMultipleSimultaneousConflicts() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(0, 4, 9);
        sudokuBoard.setValue(4, 0, 9);
        sudokuBoard.setValue(3, 3, 9);

        boolean canPlaceValue = sudokuBoard.canPlacedValue(4, 4, 9);

        assertFalse(canPlaceValue);
    }
}
