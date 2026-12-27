package com.mycompany.ludo_game;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Game {
    private final Dice dice;
    private final int maxRolls = 3;
    private final List<Player> players;
    public Board board;

    public Game(List<Player> players) {
        this.players = players;
        this.dice = new Dice();
        this.board = new Board(52);
    }

    public void playerTurn(Player player) {
        int rolls = 0;

        System.out.println(player.getName() + "'s turn:");

        while (rolls < maxRolls) {
            int diceResult = dice.roll();
            System.out.println("Dice roll: " + diceResult);

            List<String> availableMoves = new ArrayList<>();
            if (diceResult == 6 && !player.allStonesOnBoard() && player.getStones().size() < 5) {
                availableMoves.add("Add a new stone");
            }

            for (int i = 0; i < player.getStones().size(); i++) {
                int stonePosition = player.getStones().get(i);
                int newPosition = stonePosition + diceResult;

                if (stonePosition != -1 && newPosition < 52) {
                    if (!isWall(stonePosition, newPosition, player)) {
                        availableMoves.add("Move stone " + i);
                    } else {
                        System.out.println("Stone " + (i + 1) + " of " + player.getName() + " cannot move to position " + newPosition + " because of a wall.");
                    }
                }

            }

            while (!availableMoves.isEmpty()) {
                System.out.println("Available moves for " + player.getName() + ":");
                for (int i = 0; i < availableMoves.size(); i++) {
                    System.out.println(i + ": " + (availableMoves.get(i)));
                }

                int choice = getPlayerChoice(availableMoves.size());
                String chosenMove = availableMoves.get(choice);
                availableMoves.remove(choice);

                boolean extraTurnKill = false;
                boolean extraTurnWin = false;

                if (chosenMove.equals("Add a new stone")) {
                    player.addStone(player.getInitialCell());
                    System.out.println(player.getName() + " added a new stone.");
                } else {
                    int stoneIndex = Integer.parseInt(chosenMove.split(" ")[2]); // رقم الحجر
                    int stonePosition = player.getStones().get(stoneIndex);
                    int newPosition = stonePosition + diceResult;

                    extraTurnKill = killStone(newPosition, player, board);

                    player.moveStone(stoneIndex, newPosition);
                    System.out.println(player.getName() + " moved stone " + (stoneIndex)
                                       + " to position " + newPosition);

                    if (newPosition == board.getSize() - 1 - player.getInitialCell()) {
                        extraTurnWin = true;
                    }
                }

                board.updateBoard(players);
                board.displayBoard(players);

                if (extraTurnKill || extraTurnWin) {
                    if (extraTurnKill) {
                        System.out.println(player.getName() + " earned an extra turn by killing a stone!");
                    }
                    if (extraTurnWin) {
                        System.out.println(player.getName() + " reached the end of the board and earns an extra turn!");
                    }
                    rolls--;
                    diceResult = 6;
                }


                break;
            }

            rolls++;

            if (rolls >= maxRolls || diceResult != 6) {
                break;
            }
        }
    }

    public void computerTurn(Player player) {
        int rolls = 0;

        System.out.println("Computer's turn:");

        while (rolls < maxRolls) {
            int diceResult = dice.roll();
            Algo algo = new Algo();
            System.out.println("Dice roll: " + diceResult);
            StateClass state = new StateClass(board, players, player);

            List<String> availableMoves = state.getAvailableMoves(player, diceResult);

            while (!availableMoves.isEmpty()) {
                System.out.println("Available moves for " + player.getName() + ":");
                // اختيار أفضل حركة باستخدام الخوارزمية
                for (int i = 0; i < availableMoves.size(); i++) {
                    System.out.println(i + ": " + availableMoves.get(i));
                }
                Map<String, String> algoResult = algo.getBestMove(diceResult, state,
                        availableMoves);
                String chosenMove = algoResult.get("move");
                availableMoves.remove(chosenMove);
                System.out.println("eval = " + algoResult.get("eval"));

                boolean extraTurnKill = false;
                boolean extraTurnWin = false;


                if (chosenMove.equals("Add a new stone")) {
                    player.addStone(player.getInitialCell());
                    System.out.println(player.getName() + " added a new stone.");
                } else {
                    int stoneIndex = Integer.parseInt(chosenMove.split(" ")[2]);
                    int stonePosition = player.getStones().get(stoneIndex);
                    int newPosition = stonePosition + diceResult;
                    if (!isWall(stonePosition, newPosition, player)) {
                        extraTurnKill = killStone(newPosition, player, board);

                        player.moveStone(stoneIndex, newPosition);
                        System.out.println(player.getName() + " moved stone " + (stoneIndex)
                                           + " to position " + newPosition);

                        if (newPosition == board.getSize() - 1 - player.getInitialCell()) {
                            extraTurnWin = true;
                        }
                    } else {
                        System.out.println("Stone of " + player.getName() + " cannot move to position " + newPosition + " because of a wall.");
                    }

                }

                board.updateBoard(players);
                board.displayBoard(players);

                if (extraTurnKill || extraTurnWin) {
                    if (extraTurnKill) {
                        System.out.println(player.getName() + " earned an extra turn by killing a stone!");
                    }
                    if (extraTurnWin) {
                        System.out.println(player.getName() + " reached the end of the board and earns an extra turn!");
                    }
                    rolls--;
                    diceResult = 6;
                }

                break;
            }

            rolls++;

            if (rolls >= maxRolls || diceResult != 6) {
                break;
            }
        }
    }

    public boolean killStone(int newPosition, Player currentPlayer, Board board) {
        boolean killedStone = false;

        for (Player player : players) {
            if (!currentPlayer.getName().matches(player.getName())) {
                for (int i = 0; i < player.getStones().size(); i++) {
                    int stone = player.getStones().get(i);
                    if (stone == newPosition && !board.getSafeZones().contains(newPosition) && stone != (board.getSize() - player.getInitialCell() - 1)) {
                        player.getStones().set(i, -1);
                        killedStone = true;
                    }
                }
            }
        }
        return killedStone;
    }

    public boolean isWall(int currentPosition, int newPosition, Player currentPlayer) {
        // تحديد المسار (الحركة من currentPosition إلى newPosition)
        int start = Math.min(currentPosition, newPosition);
        int end = Math.max(currentPosition, newPosition);

        for (int position = start + 1; position < end; position++) {
            for (Player player : players) {
                if (!currentPlayer.getName().equals(player.getName())) {
                    // نتأكد أن الجدار ليس خاصًا باللاعب الحالي
                    int count = 0;
                    for (int stone : player.getStones()) {
                        if (stone == position) {
                            count++;
                        }
                        if(newPosition == position && count >= 2){
                            System.out.println("You can play and kill the wall!");
                            return false;
                        }
                    }

                        if (count >= 2) {
                        return true;
                    }
                }
            }
        }

        return false;
    }


    private int getPlayerChoice(int size) { // presentation logic
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice < 0 || choice >= size) {
            System.out.print("Choose a move (0 to " + (size - 1) + "): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice < 0 || choice >= size) {
                    System.out.println("Invalid choice. Please select a valid move.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        return choice;
    }
}
