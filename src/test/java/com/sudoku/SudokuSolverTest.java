package com.sudoku;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import static com.sudoku.DataFixture.createCompletedValidSudokuBoard;
import static com.sudoku.DataFixture.createDuplicateFreeBoardUnsolvableDueToEarlierWrongPlacement;
import static com.sudoku.DataFixture.createInvalidSudokuBord;
import static com.sudoku.DataFixture.createSimpleSudokuBoard;
import static com.sudoku.DataFixture.createSudokuBoardThatRequiresBacktrackingAfterFailedBranch;
import static com.sudoku.DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionHardDifficulty;
import static com.sudoku.DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty;
import static com.sudoku.UI.UserInterface.printSudokuBoard;
import com.sudoku.engine.SudokuBoard;
import com.sudoku.engine.SudokuSolver;
import com.sudoku.model.SudokuResult;
import static com.sudoku.model.SudokuResult.SOLVED;
import static com.sudoku.model.SudokuResult.UNSOLVED;

public class SudokuSolverTest {
    @Test
    public void shouldNotResolveInvalidSudokuBoard() {
        SudokuBoard sudokuBoard = createInvalidSudokuBord();
        SudokuSolver sudokuSolver = new SudokuSolver();
        printSudokuBoard(sudokuBoard);

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        printSudokuBoard(sudokuSolver.getResolvedSudoku());
        assertEquals(UNSOLVED, sudokuResult);
    }

    @Test
    public void shouldReturnUnsolvedForDuplicateFreeBoardWithEarlierWrongPlacement() {
        SudokuBoard sudokuBoard = createDuplicateFreeBoardUnsolvableDueToEarlierWrongPlacement();
        SudokuSolver sudokuSolver = new SudokuSolver();
        assertTrue(sudokuBoard.isSudokuBoardValid(sudokuBoard));

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        assertEquals(UNSOLVED, sudokuResult);
    }

    @Test
    public void shouldResolveAlreadyCompletedValidSudokuBoard() {
        SudokuBoard sudokuBoard = createCompletedValidSudokuBoard();
        SudokuSolver sudokuSolver = new SudokuSolver();

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        assertEquals(SOLVED, sudokuResult);
    }

    @Test
    public void shouldResolveSimpleSudokuWithoutUsingRecursion() {
        SudokuBoard sudokuBoard = createSimpleSudokuBoard();
        SudokuSolver sudokuSolver = new SudokuSolver();
        printSudokuBoard(sudokuBoard);

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        printSudokuBoard(sudokuSolver.getResolvedSudoku());
        assertEquals(SOLVED, sudokuResult);
    }

    @Test
    public void shouldResolveSudokuUsingRecursionMediumDifficulty() {
        SudokuBoard sudokuBoard = createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty();
        SudokuSolver sudokuSolver = new SudokuSolver();
        printSudokuBoard(sudokuBoard);

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        printSudokuBoard(sudokuSolver.getResolvedSudoku());
        assertEquals(SOLVED, sudokuResult);
    }

    @Test
    public void shouldResolveSudokuUsingRecursionHardDifficulty() {
        SudokuBoard sudokuBoard = createSudokuBordThatAlgorithmWillSolveUsingRecursionHardDifficulty();
        SudokuSolver sudokuSolver = new SudokuSolver();
        printSudokuBoard(sudokuBoard);

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        printSudokuBoard(sudokuSolver.getResolvedSudoku());
        assertEquals(SOLVED, sudokuResult);
    }

    @Test
    public void shouldTryAnotherBranchAfterFirstRecursiveBranchFails() {
        SudokuBoard sudokuBoard = createSudokuBoardThatRequiresBacktrackingAfterFailedBranch();
        SudokuSolver sudokuSolver = new SudokuSolver();

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);
        SudokuBoard resolvedSudoku = sudokuSolver.getResolvedSudoku();

        assertEquals(SOLVED, sudokuResult);
        // The solver explores a copy and leaves the input grid's candidates unchanged.
        assertEquals(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9), sudokuBoard.getPossibles(0, 6));
        assertEquals(9, resolvedSudoku.getValue(0, 6));
        assertTrue(resolvedSudoku.isSudokuBoardValid(resolvedSudoku));
    }

    @Test
    public void shouldPreserveOriginalCluesDuringRecursiveSearch() {
        SudokuBoard sudokuBoard = createSudokuBoardThatRequiresBacktrackingAfterFailedBranch();
        SudokuBoard originalBoard = sudokuBoard.deepCopy();
        SudokuSolver sudokuSolver = new SudokuSolver();

        SudokuResult sudokuResult = sudokuSolver.resolveSudoku(sudokuBoard);

        assertEquals(SOLVED, sudokuResult);
        assertOriginalCluesUnchanged(originalBoard, sudokuBoard);
        assertEquals(0, sudokuBoard.getValue(0, 6));
    }

    private void assertOriginalCluesUnchanged(SudokuBoard originalBoard, SudokuBoard sudokuBoard) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int originalValue = originalBoard.getValue(col, row);
                if (originalValue != 0) {
                    assertEquals(originalValue, sudokuBoard.getValue(col, row));
                }
            }
        }
    }
}
