package com.mycompany.ludo_game;


import java.util.ArrayList;
import java.util.List;

public class StateClass {
    private final Board board;
    private final List<Player> players;
    private final Player currentPlayer;

    public StateClass(Board board, List<Player> players, Player currentPlayer) {
        this.board = new Board(board.getSize());
        this.board.updateBoard(players);
        this.players = deepCopyPlayers(players);
        this.currentPlayer = getPlayerCopy(currentPlayer);
    }

    int evaluation() {
        int totalDistance = 0;
        int safetyScore = 0;
        int goalScore = 0;

        for (int stonePosition : currentPlayer.getStones()) {
            if (stonePosition == -1) {
                continue;
            }

            totalDistance += board.getSize() - 1 - stonePosition - currentPlayer.getInitialCell();

            if (isSafePosition(stonePosition)) {
                safetyScore += 1;
            }

            if (stonePosition == board.getSize() - 1  - currentPlayer.getInitialCell()) {
                goalScore += 100;
            }

        }

        int distanceWeight = -1;
        int safetyWeight = 2;
        int goalWeight = 10;

        return distanceWeight * totalDistance
                + safetyWeight * safetyScore
                + goalWeight * goalScore;
    }

    private boolean isSafePosition(int position) {
        return board.getSafeZones().contains(position);
    }


    public boolean isOverGame() {
        for (Player player : players) {
            if (player.getStones().stream()
                    .allMatch(pos -> pos == board.getSize() - 1 - currentPlayer.getInitialCell())) {
                return true;
            }
        }
        return false;
    }

    public List<StateClass> getNextStates(int diceResult) {
        List<StateClass> nextStates = new ArrayList<>();

        List<String> availableMoves = getAvailableMoves(currentPlayer, diceResult);

        for (String move : availableMoves) {
            StateClass newState = makeMove(move, diceResult);
            nextStates.add(newState);
        }

        return nextStates;
    }

    List<String> getAvailableMoves(Player player, int diceResult) {
        List<String> availableMoves = new ArrayList<>();
        if (diceResult == 6 && !player.allStonesOnBoard() && player.getStones().size() < 5 ) {
            availableMoves.add("Add a new stone");
        }
        for (int i = 0; i < player.getStones().size(); i++) {

            int stonePosition = player.getStones().get(i);

            if (stonePosition != -1 && stonePosition + diceResult < 52) {
                availableMoves.add("Move stone " + (i));
            }
        }

        return availableMoves;
    }

    StateClass makeMove(String move, int diceResult) {
        Board newBoard = new Board(board.getSize());
        List<Player> newPlayers = deepCopyPlayers(players);
        Player newCurrentPlayer = getPlayerCopy(currentPlayer);

        if ("Add a new stone".matches(move)) {
            newCurrentPlayer.addStone(newCurrentPlayer.getInitialCell());

        } else if (move.startsWith("Move stone")) {

            int stoneIndex = Integer.parseInt(move.split(" ")[2]);
            int currentPosition = newCurrentPlayer.getStones().get(stoneIndex);
            int newPosition = currentPosition + diceResult;

            newCurrentPlayer.moveStone(stoneIndex, newPosition);

        }
        // الهدف انسخ اللاعبين
        for (int i = 0; i < newPlayers.size(); i++) {
            if (newPlayers.get(i).getName().matches(newCurrentPlayer.getName())) {
                newPlayers.set(i, newCurrentPlayer);
            }
        }

        newBoard.updateBoard(newPlayers);

        return new StateClass(newBoard, newPlayers, newCurrentPlayer);
    }

    private List<Player> deepCopyPlayers(List<Player> players) {
        List<Player> copiedPlayers = new ArrayList<>();
        for (Player player : players) {
            copiedPlayers.add(getPlayerCopy(player));
        }
        return copiedPlayers;
    }

    private Player getPlayerCopy(Player player) {
        Player copiedPlayer = new Player(player.getName(), player.getStoneChar(), player.getInitialCell());
        for (int stone : player.getStones()) {
            copiedPlayer.addStone(stone);
        }
        return copiedPlayer;
    }

}
