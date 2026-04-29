package com.yongyao.dev;
import java.util.*;

public class Main {
    static int[][] board = {
            {5,3,0,0,7,0,0,0,0},
            {6,0,0,1,9,5,0,0,0},
            {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3},
            {4,0,0,8,0,3,0,0,1},
            {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0},
            {0,0,0,4,1,9,0,0,5},
            {0,0,0,0,8,0,0,7,9}
    };

    static int[][] solution = {
            {5,3,4,6,7,8,9,1,2},
            {6,7,2,1,9,5,3,4,8},
            {1,9,8,3,4,2,5,6,7},
            {8,5,9,7,6,1,4,2,3},
            {4,2,6,8,5,3,7,9,1},
            {7,1,3,9,2,4,8,5,6},
            {9,6,1,5,3,7,2,8,4},
            {2,8,7,4,1,9,6,3,5},
            {3,4,5,2,8,6,1,7,9}
    };

    static boolean[][] fixed = new boolean[9][9];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initFixedCells();

        System.out.println("Welcome to Sudoku!");

        while (true) {
            printBoard();

            System.out.print("Enter command: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("quit")) break;

            handleInput(input);
        }
    }

    static void initFixedCells() {
        for (int i=0;i<9;i++)
            for (int j=0;j<9;j++)
                fixed[i][j] = board[i][j] != 0;
    }

    static void printBoard() {
        System.out.println("    1 2 3 4 5 6 7 8 9");
        for (int i=0;i<9;i++) {
            System.out.print("  " + (char)('A'+i) + " ");
            for (int j=0;j<9;j++) {
                System.out.print((board[i][j]==0?"_":board[i][j]) + " ");
            }
            System.out.println();
        }
    }

    static void handleInput(String input) {

        if (input.equalsIgnoreCase("hint")) {
            giveHint();
            return;
        }

        if (input.equalsIgnoreCase("check")) {
            checkBoard();
            return;
        }

        if (input.contains("clear")) {
            int r = input.charAt(0) - 'A';
            int c = input.charAt(1) - '1';

            if (fixed[r][c]) {
                System.out.println("Invalid move. Pre-filled cell.");
                return;
            }

            board[r][c] = 0;
            System.out.println("Cleared.");
            return;
        }

        // Example: A3 5
        try {
            String[] parts = input.split(" ");
            int r = parts[0].charAt(0) - 'A';
            int c = parts[0].charAt(1) - '1';
            int val = Integer.parseInt(parts[1]);

            if (fixed[r][c]) {
                System.out.println("Invalid move. Pre-filled cell.");
                return;
            }

            if (val < 1 || val > 9) {
                System.out.println("Invalid number.");
                return;
            }

            board[r][c] = val;
            System.out.println("Move accepted.");

        } catch (Exception e) {
            System.out.println("Invalid input format.");
        }
    }

    static void giveHint() {
        for (int i=0;i<9;i++) {
            for (int j=0;j<9;j++) {
                if (board[i][j] == 0) {
                    board[i][j] = solution[i][j];
                    System.out.println("Hint: " + (char)('A'+i) + (j+1) + " = " + solution[i][j]);
                    return;
                }
            }
        }
        System.out.println("No hints available.");
    }

    static void checkBoard() {

        // check row
        for (int i=0;i<9;i++) {
            Set<Integer> set = new HashSet<>();
            for (int j=0;j<9;j++) {
                int val = board[i][j];
                if (val == 0) continue;
                if (!set.add(val)) {
                    System.out.println("Duplicate in row " + (char)('A'+i));
                    return;
                }
            }
        }

        // check column
        for (int j=0;j<9;j++) {
            Set<Integer> set = new HashSet<>();
            for (int i=0;i<9;i++) {
                int val = board[i][j];
                if (val == 0) continue;
                if (!set.add(val)) {
                    System.out.println("Duplicate in column " + (j+1));
                    return;
                }
            }
        }

        // check subgrid
        for (int br=0;br<3;br++) {
            for (int bc=0;bc<3;bc++) {
                Set<Integer> set = new HashSet<>();
                for (int i=0;i<3;i++) {
                    for (int j=0;j<3;j++) {
                        int val = board[br*3+i][bc*3+j];
                        if (val == 0) continue;
                        if (!set.add(val)) {
                            System.out.println("Duplicate in subgrid.");
                            return;
                        }
                    }
                }
            }
        }

        System.out.println("No rule violations detected.");
    }
}