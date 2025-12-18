package hu.amoba.game;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Game {
    private Board board;
    private Scanner scanner = new Scanner(System.in);
    private RandomAI ai = new RandomAI(); // Feltételezve, hogy van RandomAI osztályod

    public void start(String[] args) {
        while (true) {
            System.out.println("\n=== AMŐBA JÁTÉK ===");
            System.out.println("1 - Új játék");
            System.out.println("2 - Játék betöltése");
            System.out.println("3 - Kilépés");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                this.board = new Board(10, 10);
                play();
            } else if (choice.equals("2")) {
                if (loadGame()) {
                    play();
                }
            } else if (choice.equals("3")) {
                System.out.println("Viszlát!");
                break;
            }
        }
    }

    private void play() {
        boolean gameOver = false;
        char currentPlayer = 'x';

        while (!gameOver) {
            board.printBoard(); // Feltételezve, hogy a Board-ban van print metódus
            System.out.println("Soron következik: " + currentPlayer);
            System.out.println("Adj meg koordinátát (pl. 4 4), vagy írd: 'save', 'quit'");

            String input = scanner.nextLine().toLowerCase();

            if (input.equals("quit")) {
                break;
            } else if (input.equals("save")) {
                saveGame();
                continue; // Mentés után folytatódik ugyanaz a kör
            }

            try {
                // Felhasználó lépése
                String[] parts = input.split(" ");
                int r = Integer.parseInt(parts[0]);
                int c = Integer.parseInt(parts[1]);

                board.place(r, c, currentPlayer);

                if (board.checkWin(currentPlayer)) {
                    board.printBoard();
                    System.out.println("GRATULÁLOK! Nyertél!");
                    gameOver = true;
                } else if (board.isFull()) {
                    System.out.println("Döntetlen!");
                    gameOver = true;
                } else {
                    // Gép lépése (o)
                    System.out.println("A gép gondolkodik...");
                    var aiMove = ai.getMove(board);
                    board.place(aiMove.getRow(), aiMove.getCol(), 'o');

                    if (board.checkWin('o')) {
                        board.printBoard();
                        System.out.println("Sajnos a gép nyert!");
                        gameOver = true;
                    }
                }
            } catch (Exception e) {
                System.out.println("Hiba: Érvénytelen lépés vagy formátum! (Próbáld: 4 4)");
            }
        }
    }

    private void saveGame() {
        System.out.println("Add meg a mentés nevét:");
        String name = scanner.nextLine();
        try {
            board.saveToFile(name);
            System.out.println("Sikeres mentés!");
        } catch (IOException e) {
            System.out.println("Hiba a mentésnél: " + e.getMessage());
        }
    }

    private boolean loadGame() {
        listSaves();
        System.out.println("Melyiket töltsük be?");
        String name = scanner.nextLine();
        try {
            this.board = new Board(10, 10);
            board.loadFromFile(name);
            System.out.println("Sikeres betöltés!");
            return true;
        } catch (IOException e) {
            System.out.println("Nem sikerült a betöltés!");
            return false;
        }
    }

    private void listSaves() {
        File folder = new File(".");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".sav"));
        if (files != null && files.length > 0) {
            System.out.println("Mentett játékok:");
            for (File f : files) System.out.println("- " + f.getName().replace(".sav", ""));
        } else {
            System.out.println("Nincs mentett játék.");
        }
    }
}