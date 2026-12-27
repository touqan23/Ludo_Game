package com.mycompany.ludo_game;


import java.util.ArrayList;
import java.util.List;

public class Board {
    private final char[] boardCells;
    private final int size; //52
    List<Integer> safeZones = new ArrayList<>();

    public Board(int size) {
        this.size = size;
        this.boardCells = new char[size];
        safeZones.add(0);
        safeZones.add(8);
        safeZones.add(13);
        safeZones.add(21);
        safeZones.add(26);
        safeZones.add(34);
        safeZones.add(39);
        safeZones.add(47);

        for (int i = 0; i < size; i++) {
            boardCells[i] = ' ';
        }
        for (int safeZone : safeZones) {
            if (safeZone < size) {
                boardCells[safeZone] = 'S';
            }
        }
    }

    public List<Integer> getSafeZones() {
        return safeZones;
    }

    public void updateBoard(List<Player> players) {
        for (int i = 0; i < size; i++) {
            boardCells[i] = ' ';
        }
        for (int safeZone : safeZones) {
            if (safeZone < size) {
                boardCells[safeZone] = 'S';
            }
        }
        for (Player player : players) {
            for (int i = 0; i < player.getStones().size(); i++) {
                int stonePosition = player.getStones().get(i);
                if (stonePosition >= 0 && stonePosition < size) {
                    boardCells[stonePosition] = player.getStoneChar();
                }
            }
        }
    }

    public void displayBoard(List<Player> players) {

        String grid = """
                
                
                                                             +-------+-------+-------+
                                                             |   %c   |   %c   |   %c   |
                                                             +-------+-------+-------+
                                                             |   %c   |       |   %c   |
                                                             +-------+-------+-------+
                                                             |   %c   |       |   %c   |
                                                             +-------+-------+-------+
                                                             |   %c   |       |   %c   |
                                                             +-------+-------+-------+
                                                             |   %c   |       |   %c   |
                                                             +-------+-------+-------+
                                                             |   %c   |       |   %c   |
                +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
                |    %c  |    %c  |    %c  |   %c   |    %c  |    %c  |       |       |       |  %c    |   %c   |   %c   |   %c   |  %c    |  %c    |
                +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
                |    %c  |       |       |       |       |       |       |       |       |       |       |       |       |       |  %c    |
                +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
                |    %c  |    %c  |   %c   |   %c   |   %c   |   %c   |       |       |       |  %c    |   %c   |   %c   |   %c   |  %c    |  %c    |
                +-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+-------+
                                                             |    %c  |       |    %c  |
                                                             +-------+-------+-------+
                                                             |    %c  |       |    %c  |
                                                             +-------+-------+-------+
                                                             |    %c  |       |    %c  |
                                                             +-------+-------+-------+
                                                             |    %c  |       |   %c   |
                                                             +-------+-------+-------+
                                                             |    %c  |       |    %c  |
                                                             +-------+-------+-------+
                                                             |    %c  |   %c   |    %c  |
                                                             +-------+-------+-------+
                
                """

                .formatted(boardCells[23], boardCells[24], boardCells[25],

                        boardCells[22], boardCells[26],
                        boardCells[21], boardCells[27],
                        boardCells[20], boardCells[28],
                        boardCells[19], boardCells[29],
                        boardCells[18], boardCells[30],

                        boardCells[12], boardCells[13], boardCells[14], boardCells[15], boardCells[16], boardCells[17],
                        boardCells[31], boardCells[32], boardCells[33], boardCells[34], boardCells[35], boardCells[36],
                        boardCells[11], boardCells[37],
                        boardCells[10], boardCells[9], boardCells[8], boardCells[7], boardCells[6], boardCells[5],
                        boardCells[43], boardCells[42], boardCells[41], boardCells[40], boardCells[39], boardCells[38],

                        boardCells[4], boardCells[44],
                        boardCells[3], boardCells[45],
                        boardCells[2], boardCells[46],
                        boardCells[1], boardCells[47],
                        boardCells[0], boardCells[48],
                        boardCells[51], boardCells[50], boardCells[49]);

        System.out.println(grid);

    }

    public int getSize() {
        return size;
    }

}
