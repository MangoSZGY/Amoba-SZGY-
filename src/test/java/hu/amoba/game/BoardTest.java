package hu.amoba.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board(10, 10);
    }

    @Test
    void testBasicCoverage() {
        // Alap ágak: isInside true és false
        assertTrue(board.isInside(0, 0));
        assertFalse(board.isInside(-1, 0));
        assertFalse(board.isInside(10, 10));

        // isEmpty true és false
        assertTrue(board.isEmpty(0, 0));
        board.place(0, 0, 'x');
        assertFalse(board.isEmpty(0, 0));

        // isFull ágak
        assertFalse(board.isFull());
    }

    @Test
    void testWinAllBranches() {
        // 1. Vízszintes győzelem
        for(int i=0; i<4; i++) board.place(1, i, 'x');
        assertTrue(board.checkWin('x'));

        // 2. Olyan eset, ahol NINCS győzelem (Ez növeli az ág-lefedettséget!)
        Board b2 = new Board(10, 10);
        b2.place(0, 0, 'x');
        b2.place(0, 1, 'o'); // Megszakítja a sort
        b2.place(0, 2, 'x');
        assertFalse(b2.checkWin('x'));

        // 3. Függőleges győzelem
        Board b3 = new Board(10, 10);
        for(int i=0; i<4; i++) b3.place(i, 1, 'o');
        assertTrue(b3.checkWin('o'));

        // 4. Átlós lefelé (\)
        Board b4 = new Board(10, 10);
        for(int i=0; i<4; i++) b4.place(i, i, 'x');
        assertTrue(b4.checkWin('x'));

        // 5. Átlós felfelé (/)
        Board b5 = new Board(10, 10);
        b5.place(4, 0, 'o'); b5.place(3, 1, 'o'); b5.place(2, 2, 'o'); b5.place(1, 3, 'o');
        assertTrue(b5.checkWin('o'));
    }

    @Test
    void testFileBranches(@TempDir Path tempDir) throws IOException {
        String path = tempDir.resolve("test.sav").toString();

        // Mentés ág
        board.place(1,1,'x');
        board.saveToFile(path);

        // Betöltés létező fájlból
        Board loaded = new Board(10, 10);
        loaded.loadFromFile(path);
        assertFalse(loaded.isEmpty(1, 1));

        // Betöltés NEM létező fájlból (Ez egy fontos ág a kódodban!)
        Board empty = new Board(10, 10);
        assertDoesNotThrow(() -> empty.loadFromFile("nem_letezik_ilyen_fajl.sav"));
    }

    @Test
    void testInvalidMoveBranch() {
        board.place(5, 5, 'x');
        // Ez az ág teszteli az "if (grid[r][c] != '.')" részt a Board-ban
        assertThrows(IllegalArgumentException.class, () -> board.place(5, 5, 'o'));
    }
}