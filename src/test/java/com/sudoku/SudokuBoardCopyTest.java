package com.sudoku;

import com.sudoku.engine.SudokuBoard;
import org.junit.Ignore;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

public class SudokuBoardCopyTest {
    @Test
    public void shouldMakeShallowCopyOfSudokuBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        SudokuBoard shallowClonedSudokuBoard = sudokuBoard.shallowCopy();

        shallowClonedSudokuBoard.setValue(1, 1, 1);

        System.out.println(sudokuBoard);
        System.out.println(shallowClonedSudokuBoard);
        assertEquals(1, sudokuBoard.getValue(1, 1));
        assertEquals(1, shallowClonedSudokuBoard.getValue(1, 1));
    }

    @Test
    public void shouldMakeDeepCopyOfSudokuBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        SudokuBoard deepClonedSudokuBoard = sudokuBoard.deepCopy();

        deepClonedSudokuBoard.setValue(1, 1, 1);

        System.out.println(sudokuBoard);
        System.out.println(deepClonedSudokuBoard);
        assertEquals(0, sudokuBoard.getValue(1, 1));
        assertEquals(1, deepClonedSudokuBoard.getValue(1, 1));
    }

    @Test
    public void shouldCopyPossibleValuesIndependently() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        List<Integer> originalPossibles = sudokuBoard.getPossibles(1, 1);
        originalPossibles.remove(Integer.valueOf(2));

        SudokuBoard deepClonedSudokuBoard = sudokuBoard.deepCopy();
        List<Integer> copiedPossibles = deepClonedSudokuBoard.getPossibles(1, 1);

        assertEquals(originalPossibles, copiedPossibles);
        assertNotSame(originalPossibles, copiedPossibles);
        copiedPossibles.remove(Integer.valueOf(3));
        assertTrue(originalPossibles.contains(3));
    }
}
