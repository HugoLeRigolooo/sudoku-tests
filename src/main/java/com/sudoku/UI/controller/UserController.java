package com.sudoku.UI.controller;

import com.sudoku.engine.SudokuBoard;
import com.sudoku.model.PromptType;

public interface UserController {
    String enterData(PromptType promptType);

    boolean confirmGameResult();

    SudokuBoard putValuesOnSudokuBoard();
}
