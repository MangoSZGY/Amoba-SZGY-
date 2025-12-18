package hu.amoba.model;

public class Move {
    private final int row;
    private final int col;

    public Move(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Ezek a metódusok kellenek a Game.java-nak:
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}