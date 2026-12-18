package com.sudoku.engine;

import static com.sudoku.UI.UserInterface.printThanksForGame;
import com.sudoku.UI.controller.UserController;
import com.sudoku.model.GameResult;
import static com.sudoku.model.GameResult.NEXT;

public final class SudokuRunner {
    public void run(UserController userController) {
        SudokuGame sudokuGame = new SudokuGame();
        GameResult gameResult = sudokuGame.start(userController);

        while (gameResult == NEXT) {
            gameResult = new SudokuGame().start(userController);
        }
        printThanksForGame(sudokuGame.getSudokuDefinition().getUserName());
    }
}
