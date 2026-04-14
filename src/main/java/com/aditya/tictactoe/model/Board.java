package com.aditya.tictactoe.model;

import java.util.Arrays;

/**
 *
 */
public class Board {

    private final int size;
    private final char[][] grid;

    /**
     *
     * @param size
     */
    public Board(int size) {
        this.size = size;
        this.grid = new char[size][size];
        for (char[] row : grid)
            Arrays.fill(row, '-');
    }

    /**
     *
     * @param row
     * @param col
     * @param symbol
     * @return
     */
    public boolean update(int row, int col, char symbol) {
        if (row < 0 || col < 0 || row >= size || col >= size || grid[row][col] != '-')
            return false;
        grid[row][col] = symbol;
        return true;
    }

    /**
     *
     */
    public void display() {
        for (char[] row : grid) {
            for (char cell : row)
                System.out.print(cell + " ");
            System.out.println();
        }
    }

    /**
     *
     * @return
     */
    public int getSize() {
        return size;
    }
}
