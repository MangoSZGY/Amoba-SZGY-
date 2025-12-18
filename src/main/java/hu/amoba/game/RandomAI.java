package hu.amoba.game;

import hu.amoba.model.Move;
import java.util.Random;

public class RandomAI {
    public Move getMove(Board board) {
        Random rand = new Random();
        int r, c;
        do {
            r = rand.nextInt(10);
            c = rand.nextInt(10);
        } while (!board.isInside(r, c)); // Csak üres helyet keressen, ha akarsz ide bonyolultabbat
        return new Move(r, c);
    }
}