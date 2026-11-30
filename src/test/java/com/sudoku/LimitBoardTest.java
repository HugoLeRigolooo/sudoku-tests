package com.sudoku;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.BeforeClass;
import org.junit.Test;

import com.sudoku.engine.SudokuBoard;

public class LimitBoardTest {

    @BeforeClass
    public static void beforeAllTests() {
        System.out.println("Start tests limit values and board.");
    }

    // Coordonnées négatives lors de la lecture

    @Test
    public void shouldRejectNegativeColumnWhenGettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.getValue(-1, 0)
        );
    }

    @Test
    public void shouldRejectColumnAboveBoardWhenGettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.getValue(9, 0)
        );
    }

    @Test
    public void shouldRejectNegativeRowWhenGettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.getValue(0, -1)
        );
    }

    @Test
    public void shouldRejectRowAboveBoardWhenGettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.getValue(0, 9)
        );
    }

    // Coordonnées négatives lors de l'écriture

    @Test
    public void shouldRejectNegativeColumnWhenSettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.setValue(-1, 0, 5)
        );
    }

    @Test
    public void shouldRejectColumnAboveBoardWhenSettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.setValue(9, 0, 5)
        );
    }

    @Test
    public void shouldRejectNegativeRowWhenSettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.setValue(0, -1, 5)
        );
    }

    @Test
    public void shouldRejectRowAboveBoardWhenSettingValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IndexOutOfBoundsException.class,
                () -> board.setValue(0, 9, 5)
        );
    }

    // Valeurs valides

    @Test
    public void shouldAcceptEveryValidCoordinate() {
        SudokuBoard board = new SudokuBoard();

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                board.setValue(col, row, 5);
                assertEquals(5, board.getValue(col, row));
            }
        }
    }

    @Test
    public void shouldAcceptEmptyCellValueZero() {
        SudokuBoard board = new SudokuBoard();

        board.setValue(4, 4, 0);

        assertEquals(0, board.getValue(4, 4));
    }

    @Test
    public void shouldAcceptMinimumSudokuValue() {
        SudokuBoard board = new SudokuBoard();

        board.setValue(4, 4, 1);

        assertEquals(1, board.getValue(4, 4));
    }

    @Test
    public void shouldAcceptMaximumSudokuValue() {
        SudokuBoard board = new SudokuBoard();

        board.setValue(4, 4, 9);

        assertEquals(9, board.getValue(4, 4));
    }

    // Valeurs hors limites

    @Test
    public void shouldRejectValueBelowMinimum() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IllegalArgumentException.class,
                () -> board.setValue(4, 4, -1)
        );
    }

    @Test
    public void shouldRejectValueAboveMaximum() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IllegalArgumentException.class,
                () -> board.setValue(4, 4, 10)
        );
    }

    @Test
    public void shouldRejectMaximumNegativeIntegerValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IllegalArgumentException.class,
                () -> board.setValue(4, 4, Integer.MIN_VALUE)
        );
    }

    @Test
    public void shouldRejectMaximumPositiveIntegerValue() {
        SudokuBoard board = new SudokuBoard();

        assertThrows(
                IllegalArgumentException.class,
                () -> board.setValue(4, 4, Integer.MAX_VALUE)
        );
    }
}