package com.aditya.tictactoe.service;

import com.aditya.tictactoe.model.Board;
import com.aditya.tictactoe.model.GameStatus;
import com.aditya.tictactoe.model.Player;

import java.util.List;

/**
 *
 */
public class GameService {
    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private GameStatus status;
    private int totalMoves;

    private final int[] rowSums;
    private final int[] colSums;
    private int diaSum;
    private int antiDiaSum;

    /**
     *
     * @param size
     * @param players
     */
    public GameService(int size, List<Player> players) {
        this.board = new Board(size);
        this.players = players;
        this.status = GameStatus.PLAYING;
        this.currentPlayerIndex = 0;
        this.totalMoves = 0;
        this.rowSums = new int[size];
        this.colSums = new int[size];
    }

    /**
     *
     * @param row
     * @param col
     * @return
     */
    public boolean play(int row, int col) {
        if (status != GameStatus.PLAYING)
            return false;
        Player currentPlayer = players.get(currentPlayerIndex);
        if (!board.update(row, col, currentPlayer.symbol()))
            return false;
        totalMoves++;

        int val = currentPlayerIndex == 0 ? 1 : -1;
        rowSums[row] += val;
        colSums[col] += val;
        if (row == col)
            diaSum += val;
        if (row + col == board.getSize() - 1)
            antiDiaSum += val;

        if (checkWin(row, col))
            status = GameStatus.WIN;
        else if (totalMoves == board.getSize() * board.getSize())
            status = GameStatus.DRAW;
        else
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return true;
    }

    /**
     *
     * @param row
     * @param col
     * @return
     */
    public boolean checkWin(int row, int col) {
        int winningNumber = board.getSize();
        return Math.abs(rowSums[row]) == winningNumber
                || Math.abs(colSums[col]) == winningNumber
                || Math.abs(diaSum) == winningNumber
                || Math.abs(antiDiaSum) == winningNumber;
    }

    /**
     *
     * @return
     */
    public GameStatus getStatus() {
        return status;
    }

    /**
     *
     */
    public void displayBoard() {
        board.display();
    }

    /**
     *
     * @return
     */
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
}
