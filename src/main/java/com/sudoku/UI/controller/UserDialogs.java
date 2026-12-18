package com.sudoku.UI.controller;

import java.util.Scanner;

import static com.sudoku.UI.UserInterface.printErrorMessage;
import static com.sudoku.UI.UserInterface.printValidCharacters;
import com.sudoku.model.Coords;

public class UserDialogs {
    public static Coords getCellValue(Scanner scanner) {
        while (true) {
            printValidCharacters();
            String s = scanner.nextLine();
            try {
                int row = Integer.parseInt(s.substring(0, 1));
                int col = Integer.parseInt(s.substring(1, 2));
                int value = Integer.parseInt(s.substring(2, 3));
                if (row <= 8 && col <= 8 && value >= 0 && s.length() == 3) {
                    return new Coords(row, col, value);
                } else {
                    printErrorMessage();
                }
            } catch (Exception e) {
                printErrorMessage();
            }
        }
    }
}
