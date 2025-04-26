package com.cm6123.monopoly.game;

import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;

import java.util.HashMap;
import java.util.Random;

public class GameBoard {
    /**
     * The number of spaces on this board.
     */
    private final Integer spaces;
    /**
     * The board as a hashmap, with an integer (Square Number) indexing the space type.
     */
    private final HashMap<Integer, Space>  board = new HashMap<Integer, Space>();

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
    public HashMap<Integer, Space> getBoard(){
        board.put(1,new Space(SpaceType.HOME));
        Integer conZone = addConZone();
        for (int i = 1; i < spaces; i++) {
            if (i == conZone){
                for (int j = 0; j < 3; j++) {
                    board.put(conZone + j, new Space(SpaceType.CONZONE));
                }
                i += 2;
            } else {
                board.put(i + 1, new Space(SpaceType.ROAD));
            }
        }

        return board;
    }

    /**
     * Adds a congestion zone to a board.
     *
     * @return the start of the congestion zone
     */
    public Integer addConZone(){
        Random rand = new Random();
        Integer tempRand = rand.nextInt(spaces - 1) + 2;
        Integer zoneSpace = tempRand;
        return zoneSpace;
    }
}
