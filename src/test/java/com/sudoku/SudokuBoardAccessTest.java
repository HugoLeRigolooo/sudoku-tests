package com.sudoku;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.sudoku.engine.SudokuBoard;

public class SudokuBoardAccessTest {
    @Test
    public void shouldReadValueFromBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();

        int number = sudokuBoard.getValue(3, 3);

        assertEquals(0, number);
    }

    @Test
    public void shouldPlaceValueOnBoard() {
        SudokuBoard sudokuBoard = new SudokuBoard();

        sudokuBoard.setValue(2, 4, 9);

        assertEquals(9, sudokuBoard.getValue(2, 4));
    }

    @Test
    public void shouldReadWhatWasPlaced() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(2, 4, 9);

        int number = sudokuBoard.getValue(2, 4);

        assertEquals(9, number);
    }

    @Test
    public void shouldValidateEmptyCell() {
        SudokuBoard sudokuBoard = new SudokuBoard();
        sudokuBoard.setValue(3, 3, 9);

        boolean cellEmpty = sudokuBoard.isCellEmpty(0, 0);
        boolean cellWithNumber = sudokuBoard.isCellEmpty(3, 3);

        assertTrue(cellEmpty);
        assertFalse(cellWithNumber);
    }

    @Test
    public void shouldGetPossibleValuesOfSudokuElement() {
        SudokuBoard sudokuBoard = new SudokuBoard();

        List<Integer> possibles = sudokuBoard.getPossibles(3, 3);

        assertEquals(9, possibles.size());
    }

    @Test
    public void shouldDetectEmptyCellWithoutPossibleValues() {
        // test exploite un défaut d'encapsulation getPossibles() retourne la référence directe à la liste interne, permettant possibles.clear() qui modifie directement l'état de l'objet.
        SudokuBoard sudokuBoard = new SudokuBoard();
        List<Integer> possibles = sudokuBoard.getPossibles(3, 3);

        possibles.clear();

        assertTrue(sudokuBoard.isCellEmpty(3, 3));
        assertTrue(sudokuBoard.getPossibles(3, 3).isEmpty());
    }
}
