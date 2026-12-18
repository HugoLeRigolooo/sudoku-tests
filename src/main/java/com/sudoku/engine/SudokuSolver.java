package com.sudoku.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static com.sudoku.engine.SudokuBoard.SIZE;
import com.sudoku.engine.SudokuElement;
import com.sudoku.model.Coords;
import com.sudoku.model.SudokuResult;
import static com.sudoku.model.SudokuResult.SOLVED;
import static com.sudoku.model.SudokuResult.UNSOLVED;

public class SudokuSolver {
    private static final int MIN_EMPTY_CELLS_FOR_BACKTRACKING = 2;
    private SudokuBoard resolvedSudoku;

    public SudokuResult resolveSudoku(SudokuBoard sudokuBoard) {
        return resolveSudokuInternal(sudokuBoard.deepCopy());
    }

    private SudokuResult resolveSudokuInternal(SudokuBoard sudokuBoard) {
        if (!sudokuBoard.isSudokuBoardValid(sudokuBoard)) {
            resolvedSudoku = sudokuBoard;
            return UNSOLVED;
        }
        boolean changed = true;
        while (changed) {
            resolveStageOne(sudokuBoard);
            changed = resolveStageTwo(sudokuBoard);
        }
        if (isSudokuSolved(sudokuBoard)) {
            resolvedSudoku = sudokuBoard;
            return SOLVED;
        } else {
            List<Coords> emptyCells = getUnsolvedCells(sudokuBoard);
            if (emptyCells.size() < MIN_EMPTY_CELLS_FOR_BACKTRACKING) {
                resolvedSudoku = sudokuBoard;
                return UNSOLVED;
            }
            for (Coords cell : emptyCells) {
                for (Integer value : sudokuBoard.getPossibles(cell.getCol(), cell.getRow())) {
                    SudokuBoard sudokuBoardCopy = sudokuBoard.deepCopy();
                    sudokuBoardCopy.setValue(cell.getCol(), cell.getRow(), value);
                    sudokuBoardCopy.removePossible(cell.getCol(), cell.getRow(), value);
                    if (resolveSudokuInternal(sudokuBoardCopy) == SOLVED) return SOLVED;
                }
            }
            return UNSOLVED;
        }
    }

    public SudokuBoard getResolvedSudoku() {
        return resolvedSudoku == null ? null : resolvedSudoku.deepCopy();
    }

    private void resolveStageOne(SudokuBoard sudokuBoard) {
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (sudokuBoard.isCellEmpty(col, row)) {
                    removeFromRow(sudokuBoard, col, row);
                    removeFromCol(sudokuBoard, col, row);
                    removeFromBox(sudokuBoard, col, row);
                }
            }
        }
    }

    private boolean resolveStageTwo(SudokuBoard sudokuBoard) {
        boolean changed = false;
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (sudokuBoard.getPossibles(col, row).size() == 1 && sudokuBoard.isCellEmpty(col, row)) {
                    if (sudokuBoard.canPlacedValue(col, row, sudokuBoard.getPossibles(col, row).get(0))) {
                        sudokuBoard.setValue(col, row, sudokuBoard.getPossibles(col, row).get(0));
                        changed = true;
                    }
                }
            }
        }
        return changed;
    }

    private void removeFromRow(SudokuBoard sudokuBoard, int col, int row) {
        for (int n = 0; n < SIZE; n++) {
            int value = sudokuBoard.getValue(n, row);
            if (value != SudokuElement.EMPTY) {
                sudokuBoard.removePossible(col, row, value);
            }
        }
    }

    private void removeFromCol(SudokuBoard sudokuBoard, int col, int row) {
        for (int n = 0; n < SIZE; n++) {
            int value = sudokuBoard.getValue(col, n);
            if (value != SudokuElement.EMPTY) {
                sudokuBoard.removePossible(col, row, value);
            }
        }
    }

    private void removeFromBox(SudokuBoard sudokuBoard, int col, int row) {
        int boxX = col / 3;
        int boxY = row / 3;
        for (int dx = 0; dx < 3; dx++) {
            for (int dy = 0; dy < 3; dy++) {
                int value = sudokuBoard.getValue(boxX * 3 + dx, boxY * 3 + dy);
                if (value != SudokuElement.EMPTY) {
                    sudokuBoard.removePossible(col, row, value);
                }
            }
        }
    }

    private boolean isSudokuSolved(SudokuBoard sudokuBoard) {
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (sudokuBoard.isCellEmpty(col, row)) {
                    return false;
                }
            }
        }
        return true;
    }

    private List<Coords> getUnsolvedCells(SudokuBoard sudokuBoard) {
        List<Coords> coords = new ArrayList<>();
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (sudokuBoard.isCellEmpty(col, row)) {
                    coords.add(new Coords(row, col));
                }
            }
        }
        return coords;
    }
}
