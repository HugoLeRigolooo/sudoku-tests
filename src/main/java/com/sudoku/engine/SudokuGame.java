package com.sudoku.engine;

import static com.sudoku.UI.UserInterface.printSolvedSudokuBoard;
import static com.sudoku.UI.UserInterface.printThanksForGame;
import static com.sudoku.UI.UserInterface.printUnsolvedSudokuBoard;
import com.sudoku.UI.controller.UserController;
import com.sudoku.model.GameResult;
import static com.sudoku.model.GameResult.END;
import static com.sudoku.model.GameResult.NEXT;
import static com.sudoku.model.PromptType.NAME;
import com.sudoku.model.SudokuDefinition;
import static com.sudoku.model.SudokuResult.SOLVED;

public final class SudokuGame {
    private SudokuDefinition sudokuDefinition;

    public GameResult start(UserController userController) {
        sudokuDefinition = createSudokuDefinition(userController);
        SudokuSolver sudokuSolver = new SudokuSolver();
        if (sudokuDefinition.getSudokuBoard().isExitForced()) {
            printThanksForGame(sudokuDefinition.getUserName());
        } else if (sudokuSolver.resolveSudoku(sudokuDefinition.getSudokuBoard()) == SOLVED) {
            printSolvedSudokuBoard(sudokuSolver.getResolvedSudoku());
        } else {
            printUnsolvedSudokuBoard(sudokuSolver.getResolvedSudoku());
        }
        return (userController.confirmGameResult()) ? NEXT : END;
    }

    public SudokuDefinition getSudokuDefinition() {
        return sudokuDefinition == null
                ? null
                : new SudokuDefinition(sudokuDefinition.getUserName(), sudokuDefinition.getSudokuBoard());
    }

    private SudokuDefinition createSudokuDefinition(UserController userController) {
        String userName = userController.enterData(NAME);
        SudokuBoard sudokuBoardWithValues = userController.putValuesOnSudokuBoard();
        return new SudokuDefinition(userName, sudokuBoardWithValues);
    }
}
