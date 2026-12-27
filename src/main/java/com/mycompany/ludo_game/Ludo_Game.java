/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ludo_game;

/**
 *
 * @author Asus
 */
import java.util.List;

public class Ludo_Game {

    public static void main(String[] args) {
       Player player1 = new Player("player 1", 'M', 0);
        Player player2 = new Player("player 2", 'C', 26);

        List<Player> players = List.of(player1, player2);

        Game game = new Game(players);
        game.board.displayBoard(players);
        while (true) {
            game.playerTurn(player1);
            game.computerTurn(player2);
        }
    }
}
