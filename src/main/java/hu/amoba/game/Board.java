package hu.amoba.game;

import java.io.*;

public class Board {
    private int rows, cols;
    private char[][] grid;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = '.';
            }
        }
    }

    public void printBoard() {
        System.out.print("  ");
        for (int c = 0; c < cols; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
        for (int i = 0; i < rows; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void place(int r, int c, char player) {
        if (!isInside(r, c) || grid[r][c] != '.') {
            throw new IllegalArgumentException("Érvénytelen lépés!");
        }
        grid[r][c] = player;
    }

    public boolean isEmpty(int r, int c) {
        return isInside(r, c) && grid[r][c] == '.';
    }

    public boolean isInside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public boolean checkWin(char p) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (checkDirection(r, c, 0, 1, p) || // vízszintes
                        checkDirection(r, c, 1, 0, p) || // függőleges
                        checkDirection(r, c, 1, 1, p) || // átlós \
                        checkDirection(r, c, 1, -1, p))  // átlós /
                    return true;
            }
        }
        return false;
    }

    private boolean checkDirection(int r, int c, int dr, int dc, char p) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            int nr = r + i * dr;
            int nc = c + i * dc;
            if (isInside(nr, nc) && grid[nr][nc] == p) {
                count++;
            } else {
                break;
            }
        }
        return count == 4;
    }

    public boolean isFull() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '.') return false;
            }
        }
        return true;
    }

    public void saveToFile(String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(rows + " " + cols);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    writer.print(grid[i][j]);
                }
                writer.println();
            }
        }
    }

    public void loadFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            if (line == null) return;
            String[] size = line.split(" ");
            this.rows = Integer.parseInt(size[0]);
            this.cols = Integer.parseInt(size[1]);
            this.grid = new char[rows][cols];
            for (int i = 0; i < rows; i++) {
                String rowData = reader.readLine();
                if (rowData != null) {
                    for (int j = 0; j < cols && j < rowData.length(); j++) {
                        grid[i][j] = rowData.charAt(j);
                    }
                }
            }
        }
    }
}