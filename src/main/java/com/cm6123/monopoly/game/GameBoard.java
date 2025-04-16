package com.cm6123.monopoly.game;

import com.cm6123.monopoly.spaces.SpaceType;

import java.util.HashMap;

public class GameBoard {
    /**
     * The number of spaces on this board.
     */
    private final Integer spaces;
    /**
     * The board as a hashmap, with an integer (Square Number) indexing the space type.
     */
    private final HashMap<Integer, SpaceType>  board = new HashMap<Integer, SpaceType>();

    /**
     * Construct a game board with the given number of spaces.
     *
     * @param numberOfSpaces the number of spaces that will be on the board.
     */
    public GameBoard(final Integer numberOfSpaces){
        this.spaces = numberOfSpaces;
    }

    /**
     * Generate a game board with the given number of spaces, starting with a Home square.
     *
     * @return the HashMap of the game board.
     */
    public HashMap<Integer, SpaceType> getBoard(){
        board.put(1, SpaceType.HOME);
        for (int i = 1; i < spaces; i++) {
            board.put(i + 1, SpaceType.ROAD);
        }
        return board;
    }
}
