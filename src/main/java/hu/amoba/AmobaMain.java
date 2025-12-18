package hu.amoba;

import hu.amoba.game.Game;

public class AmobaMain {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to Amoba!");

        new Game().start(args);
    }
}