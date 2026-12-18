package com.sudoku.engine;

import java.util.ArrayList;
import java.util.List;

import static com.sudoku.engine.SudokuBoard.SIZE;

public class SudokuElement {
    static final int EMPTY = 0;
    private int value = EMPTY;
    private List<Integer> possibles = new ArrayList<>();

    public SudokuElement() {
        for (int i = 1; i <= SIZE; i++) {
            possibles.add(i);
        }
    }

    public List<Integer> getPossibles() {
        return new ArrayList<>(possibles);
    }

    List<Integer> getMutablePossibles() {
        return possibles;
    }

    public void setPossibles(List<Integer> possibles) {
        this.possibles = new ArrayList<>(possibles);
    }

    void removePossible(int possible) {
        possibles.remove(Integer.valueOf(possible));
    }

    SudokuElement copy() {
        SudokuElement copy = new SudokuElement();
        copy.value = value;
        copy.setPossibles(possibles);
        return copy;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (value < 0 || value > 9) {
            throw new IllegalArgumentException("La valeur doit être comprise entre 0 et 9");
        }
        this.value = value;
    }

    @Override
    public String toString() {
        return value == EMPTY ? " " : Integer.toString(value);
    }
}
