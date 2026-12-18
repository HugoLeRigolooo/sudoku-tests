package com.sudoku.engine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.sudoku.engine.SudokuElement.EMPTY;
import com.sudoku.model.Coords;

public class SudokuBoard extends Prototype {
    static final int SIZE = 9;
    private boolean forceExit;
    private List<SudokuRow> rows = new ArrayList<>();

    public SudokuBoard() {
        for (int i = 0; i < 9; i++) {
            rows.add(new SudokuRow());
        }
    }

    public int getValue(int columnNumber, int rowNumber) {
        return rows.get(rowNumber).getValue(columnNumber);
    }

    public void setValue(int columnNumber, int rowNumber, int value) {
        rows.get(rowNumber).setValue(columnNumber, value);
    }

    public void setValue(Coords coords) {
        rows.get(coords.getRow()).setValue(coords.getCol(), coords.getValue());
    }

    public List<Integer> getPossibles(int columnNumber, int rowNumber) {
        return rows.get(rowNumber).getPossibles(columnNumber);
    }

    List<Integer> getMutablePossibles(int columnNumber, int rowNumber) {
        return rows.get(rowNumber).getMutablePossibles(columnNumber);
    }

    void removePossible(int columnNumber, int rowNumber, int value) {
        rows.get(rowNumber).removePossible(columnNumber, value);
    }

    public boolean isCellEmpty(int columnNumber, int rowNumber) {
        return rows.get(rowNumber).getValue(columnNumber) == EMPTY;
    }

    public boolean isExitForced() {
        return forceExit;
    }

    public void setForceExit(boolean forceExit) {
        this.forceExit = forceExit;
    }

    public SudokuBoard shallowCopy() {
        SudokuBoard clone = null;
        try {
            clone = (SudokuBoard) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        return clone;
    }

    public SudokuBoard deepCopy() {
        SudokuBoard deepClonedSudokuBoard = new SudokuBoard();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                deepClonedSudokuBoard.setValue(col, row, getValue(col, row));
                deepClonedSudokuBoard.rows.get(row).setPossibles(col, getPossibles(col, row));
            }
        }
        deepClonedSudokuBoard.setForceExit(forceExit);
        return deepClonedSudokuBoard;
    }

    @Override
    public String toString() {
        StringBuilder display = new StringBuilder("  +-------+-------+-------+\n");
        for (int row = 0; row < SIZE; row++) {
            display.append("  | ");
            for (int column = 0; column < SIZE; column++) {
                int value = getValue(column, row);
                display.append(value == EMPTY ? " " : Integer.toString(value));
                if (column == 2 || column == 5) {
                    display.append(" | ");
                } else if (column < SIZE - 1) {
                    display.append(' ');
                }
            }
            display.append(" |\n");
            if (row == 2 || row == 5 || row == SIZE - 1) {
                display.append("  +-------+-------+-------+\n");
            }
        }
        return display.toString();
    }

    public boolean isSudokuBoardValid(SudokuBoard sudokuBoard) {
        Set<Integer> valuesInRow = new HashSet<>();
        Set<Integer> valuesInColumn = new HashSet<>();
        Set<Integer> valuesInBox = new HashSet<>();

        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                if (hasDuplicateNumberInLine(sudokuBoard, valuesInRow, row, column, column == SIZE - 1)) {
                    return false;
                }
                if (hasDuplicateNumberInLine(sudokuBoard, valuesInColumn, column, row, column == SIZE - 1)) {
                    return false;
                }
                if (hasDuplicateNumberInBox(sudokuBoard, valuesInBox, row, column)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean canPlacedValue(int columnNumber, int rowNumber, int value) {
        return !isNumberPlacedInRow(rowNumber, value) &&
                !isNumberPlacedInColumn(columnNumber, value) &&
                !isNumberPlacedInBox(columnNumber, rowNumber, value);
    }

    private boolean isNumberPlacedInRow(int rowNumber, int value) {
        for (int i = 0; i < SIZE; i++) {
            if (rows.get(rowNumber).getValue(i) == value) return true;
        }
        return false;
    }

    private boolean isNumberPlacedInColumn(int columnNumber, int value) {
        for (int i = 0; i < SIZE; i++) {
            if (rows.get(i).getValue(columnNumber) == value) return true;
        }
        return false;
    }

    private boolean isNumberPlacedInBox(int columnNumber, int rowNumber, int value) {
        int boxRow = rowNumber / 3;
        int boxColumn = columnNumber / 3;

        for (int col = boxColumn * 3; col < boxColumn * 3 + 3; col++) {
            for (int row = boxRow * 3; row < boxRow * 3 + 3; row++) {
                if (rows.get(row).getValue(col) == value)
                    return true;
            }
        }
        return false;
    }

    private boolean hasDuplicateNumberInLine(SudokuBoard sudokuBoard, Set<Integer> valuesInSet, int x, int y, boolean isEndOfLine) {
        if (sudokuBoard.rows.get(x).getValue(y) != 0) {
            if (!valuesInSet.add(sudokuBoard.rows.get(x).getValue(y))) {
                return true;
            }
        }
        if (isEndOfLine) valuesInSet.clear();
        return false;
    }

    private boolean hasDuplicateNumberInBox(SudokuBoard sudokuBoard, Set<Integer> valuesInSet, int rowNumber, int columnNumber) {
        int boxRow = rowNumber / 3;
        int boxColumn = columnNumber / 3;

        for (int col = boxColumn * 3; col < boxColumn * 3 + 3; col++) {
            for (int row = boxRow * 3; row < boxRow * 3 + 3; row++) {
                if (sudokuBoard.rows.get(row).getValue(col) != 0) {
                    if (!valuesInSet.add(sudokuBoard.rows.get(row).getValue(col))) {
                        return true;
                    }
                }
            }
        }
        valuesInSet.clear();
        return false;
    }
}
