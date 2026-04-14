package com.aditya.tictactoe;

import com.aditya.tictactoe.model.GameStatus;
import com.aditya.tictactoe.model.Player;
import com.aditya.tictactoe.service.GameService;

import java.util.List;
import java.util.Scanner;

/**
 *
 */
public class Driver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Player p1 = new Player("Aditya", 'x');
        Player p2 = new Player("Neha", 'o');

        GameService game = new GameService(3, List.of(p1, p2));

        while (game.getStatus() == GameStatus.PLAYING) {
            game.displayBoard();
            System.out.println("It's your turn to play " + game.getCurrentPlayer().name() + "! Your symbol is: '" + game.getCurrentPlayer().symbol() + "'.11 Please choose your row and column: ");
            int r = scanner.nextInt();
            int c = scanner.nextInt();
            if (!game.play(r, c))
                System.out.println("Invalid move! Try again.");
        }

        game.displayBoard();
        System.out.println("Game result : " + game.getStatus());
    }
}
