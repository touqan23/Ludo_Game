package com.mycompany.ludo_game;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name; // player 1,2
    private final List<Integer> stones;
    private final char stoneChar; // M C
    private final int initialCell; // 0 26

    public Player(String name, char stoneChar, int initialCell) {
        this.name = name;
        this.stones = new ArrayList<>();
        this.stoneChar = stoneChar; // m c
        this.initialCell = initialCell;
        stones.add(-1);
    }


    public String getName() {
        return name;
    }

    public List<Integer> getStones() {
        return stones;
    }

    public char getStoneChar() {
        return stoneChar;
    }

    public int getInitialCell() {
        return initialCell;
    }

    public void addStone(int position) {
        stones.add(position);
    }

    public void moveStone(int stoneIndex, int newPosition) { // stone index not board index
        if (stoneIndex >= 0 && stoneIndex < stones.size()) {
            stones.set(stoneIndex, newPosition);
        }
    }

    public boolean allStonesOnBoard() {
        for (int pos : stones) {
            if (pos == -1) {
                return false;
            }
        }
        return true;
    }
}
