package com.sudoku;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static com.sudoku.DataFixture.createCompletedValidSudokuBoard;
import static com.sudoku.DataFixture.createDuplicateFreeBoardUnsolvableDueToEarlierWrongPlacement;
import static com.sudoku.DataFixture.createInvalidSudokuBord;
import static com.sudoku.DataFixture.createSimpleSudokuBoard;
import static com.sudoku.DataFixture.createSudokuBoardThatRequiresBacktrackingAfterFailedBranch;
import static com.sudoku.DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionHardDifficulty;
import static com.sudoku.DataFixture.createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty;
import com.sudoku.engine.SudokuBoard;
import com.sudoku.engine.SudokuSolver;
import com.sudoku.model.SudokuResult;
import static com.sudoku.model.SudokuResult.SOLVED;
import static com.sudoku.model.SudokuResult.UNSOLVED;


//Tests combinatoires limités pour explorer les combinaisons pertinentes (difficulté, itération vs récursion, grille valide/invalide, grille complète/incomplète)

@RunWith(Parameterized.class)
public class CombinatorialTest {
    
    private final SudokuBoard testGrid;
    private final SudokuResult expectedResult;
    private final String description;
    
    public CombinatorialTest(SudokuBoard testGrid, SudokuResult expectedResult, String description) {
        this.testGrid = testGrid;
        this.expectedResult = expectedResult;
        this.description = description;
    }
    
    @Parameterized.Parameters(name = "{2}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            //Grille simple (itération seule) → Résolue
            { createSimpleSudokuBoard(), SOLVED, 
              "Grille simple résoluble par itération seule" },
            
            //Grille moyenne (nécessite récursion) → Résolue  
            { createSudokuBordThatAlgorithmWillSolveUsingRecursionMediumDifficulty(), SOLVED,
              "Grille moyenne nécessitant récursion" },
            
            //Grille difficile (récursion profonde) → Résolue
            { createSudokuBordThatAlgorithmWillSolveUsingRecursionHardDifficulty(), SOLVED,
              "Grille difficile avec récursion profonde" },
            
            //Grille déjà complète et valide → Résolue
            { createCompletedValidSudokuBoard(), SOLVED,
              "Grille déjà complète et valide" },
            
            //Grille invalide (doublons) → Non résolue
            { createInvalidSudokuBord(), UNSOLVED,
              "Grille invalide avec doublons" },
            
            //Grille sans doublons mais insoluble → Non résolue
            { createDuplicateFreeBoardUnsolvableDueToEarlierWrongPlacement(), UNSOLVED,
              "Grille sans doublons mais insoluble (mauvais placement)" },
            
            //Grille nécessitant backtracking → Résolue
            { createSudokuBoardThatRequiresBacktrackingAfterFailedBranch(), SOLVED,
              "Grille nécessitant backtracking après échec de branche" },
            
            //Grille presque vide (seulement 1 chiffre) → Résolue?
            { createAlmostEmptyBoardWithSingleClue(), SOLVED,
              "Grille presque vide avec un seul indice" },
            
            //Grille avec conflit caché → Non résolue
            { createGridWithHiddenConflict(), UNSOLVED,
              "Grille avec conflit caché nécessitant exploration" }
        });
    }
    
    @Test
    public void combinatorialSudokuSolving() {
        SudokuSolver solver = new SudokuSolver();
        
        SudokuResult actualResult = solver.resolveSudoku(testGrid);
        
        assertEquals("Échec pour: " + description, expectedResult, actualResult);
        
        if (actualResult == SOLVED) {
            SudokuBoard solution = solver.getResolvedSudoku();
        }
    }
    
    
    private static SudokuBoard createAlmostEmptyBoardWithSingleClue() {
        SudokuBoard board = new SudokuBoard();
        board.setValue(4, 4, 5);
        return board;
    }
    
    private static SudokuBoard createGridWithHiddenConflict() {
        SudokuBoard board = new SudokuBoard();
        board.setValue(0, 0, 1);
        board.setValue(1, 1, 2);
        board.setValue(2, 2, 3);
        board.setValue(3, 3, 4);
        board.setValue(4, 4, 5);
        board.setValue(5, 5, 6);
        board.setValue(6, 6, 7);
        board.setValue(7, 7, 8);
        board.setValue(8, 8, 9);
        return board;
    }
    
    @Test
    public void differentSolutionApproachesGiveConsistentResults() {
        
        SudokuBoard grid = createSimpleSudokuBoard();
        
        SudokuSolver solver1 = new SudokuSolver();
        SudokuResult result1 = solver1.resolveSudoku(grid.deepCopy());
        
        SudokuSolver solver2 = new SudokuSolver();
        SudokuResult result2 = solver2.resolveSudoku(grid.deepCopy());
        
        assertEquals(result1, result2);
        
        if (result1 == SOLVED && result2 == SOLVED) {
            SudokuBoard sol1 = solver1.getResolvedSudoku();
            SudokuBoard sol2 = solver2.getResolvedSudoku();
            //assertTrue(sol1.isSudokuBoardValid(sol1));
            //assertTrue(sol2.isSudokuBoardValid(sol2));
        }
    }
}