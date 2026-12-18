package com.sudoku.engine;

import java.util.ArrayList;
import java.util.List;

public class SudokuRow {
    private List<SudokuElement> columns = new ArrayList<>();

    public SudokuRow() {
        for (int i = 0; i < 9; i++) {
            columns.add(new SudokuElement());
        }
    }

    public List<SudokuElement> getColumns() {
        List<SudokuElement> copies = new ArrayList<>();
        for (SudokuElement column : columns) {
            copies.add(column.copy());
        }
        return copies;
    }

    int getValue(int column) {
        return columns.get(column).getValue();
    }

    void setValue(int column, int value) {
        columns.get(column).setValue(value);
    }

    List<Integer> getPossibles(int column) {
        return columns.get(column).getPossibles();
    }

    List<Integer> getMutablePossibles(int column) {
        return columns.get(column).getMutablePossibles();
    }

    void setPossibles(int column, List<Integer> possibles) {
        columns.get(column).setPossibles(possibles);
    }

    void removePossible(int column, int value) {
        columns.get(column).removePossible(value);
    }

    @Override
    public String toString() {
        StringBuilder display = new StringBuilder("| ");
        for (int column = 0; column < columns.size(); column++) {
            display.append(columns.get(column));
            if (column == 2 || column == 5) {
                display.append(" | ");
            } else if (column < columns.size() - 1) {
                display.append(' ');
            }
        }
        return display.append(" |").toString();
    }
}
