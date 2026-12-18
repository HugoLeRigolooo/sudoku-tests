package com.sudoku;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import static com.sudoku.DataFixture.createCompletedValidSudokuBoard;
import static com.sudoku.DataFixture.createSimpleSudokuBoard;
import static com.sudoku.DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty;
import com.sudoku.engine.SudokuBoard;
import com.sudoku.engine.SudokuSolver;
import com.sudoku.model.SudokuResult;
import static com.sudoku.model.SudokuResult.SOLVED;

public class PropertyTest {

    @Test
    public void solverIsIdempotent_resolvingSolvedGridReturnsSameGrid() {
        // Propriété: résoudre une grille déjà résolue doit retourner la même grille
        SudokuBoard solvedGrid = createCompletedValidSudokuBoard();
        SudokuSolver solver = new SudokuSolver();
        
        SudokuResult result = solver.resolveSudoku(solvedGrid);
        
        assertEquals(SOLVED, result);
        assertEquals(solvedGrid.toString(), solver.getResolvedSudoku().toString());
    }

    @Test
    public void solverIsDeterministic_sameGridGivesSameResult() {
        // Propriété: pour une même grille, le solveur doit toujours produire le même résultat
        SudokuBoard grid = createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty();
        SudokuSolver solver1 = new SudokuSolver();
        SudokuSolver solver2 = new SudokuSolver();
        
        SudokuResult result1 = solver1.resolveSudoku(grid.deepCopy());
        SudokuResult result2 = solver2.resolveSudoku(grid.deepCopy());
        
        assertEquals(result1, result2);
    }

    @Test
    public void originalCluesArePreserved_cluesNeverChangedDuringSolving() {
        // Propriété: les valeurs initiales ne doivent jamais être modifiés pendant la résolution
        SudokuBoard grid = createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty();
        SudokuBoard original = grid.deepCopy();
        SudokuSolver solver = new SudokuSolver();

        solver.resolveSudoku(grid);
        
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int originalValue = original.getValue(col, row);
                if (originalValue != 0) {
                    assertEquals(originalValue, grid.getValue(col, row));
                }
            }
        }
    }

    @Test
    public void solutionRespectsRules() {
        // Propriété: si le solveur trouve une solution, cette solution doit respecter toutes les règles Sudoku, ne vérifie pas que la solution est complète
        SudokuBoard grid = createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty();
        SudokuSolver solver = new SudokuSolver();
        
        SudokuResult result = solver.resolveSudoku(grid);
        
        if (result == SOLVED) {
            assertTrue(solver.getResolvedSudoku().isSudokuBoardValid(solver.getResolvedSudoku()));
        }
    }

    @Test
    public void solverProducesValidCompleteSolution() {
        // Propriété : une solution trouvée doit être à la fois valide et complète (pas de cases vides)
        SudokuBoard grid = createSimpleSudokuBoard();
        SudokuSolver solver = new SudokuSolver();
        
        SudokuResult result = solver.resolveSudoku(grid);
        
        if (result == SOLVED) {
            SudokuBoard solution = solver.getResolvedSudoku();
            assertTrue(solution.isSudokuBoardValid(solution));
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    assertTrue(!solution.isCellEmpty(col, row));
                }
            }
        }
    }
}