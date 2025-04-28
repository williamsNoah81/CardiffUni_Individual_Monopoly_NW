package com.cm6123.monopoly.game;

import com.cm6123.monopoly.spaces.ConZone;
import com.cm6123.monopoly.spaces.Home;
import com.cm6123.monopoly.spaces.Property;
import com.cm6123.monopoly.spaces.Road;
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
    private final HashMap<Integer, Space>  board = new HashMap<>();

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
        board.put(1,new Home());
        for (int i = 1; i < spaces; i++) {
                board.put(i + 1, new Road());
        }
        addConZone();
        return board;
    }

    /**
     * Adds a congestion zone to a board.
     */
    public void addConZone(){
        Random rand = new Random();
        Integer tempRand = rand.nextInt(spaces - 3) + 1;
        for (int i = 0; i < 3; i++) {
            board.replace(tempRand + i, new ConZone());
        }
    }

    /**
     * Adds properties to a board.
     */
    public void addProperties(){
        Random rand = new Random();

        Integer numOfProperties = Math.round(spaces/4) ;
        Integer tempRand = rand.nextInt(spaces - 1);
        for (int i = 0; i < numOfProperties; i++) {
            board.replace(tempRand + i, new Property());
        }
    }

    /**
     * Creates an instance of and calls the operation for the space.
     *
     * @param currentPlayer the player whose turn it is.
     *
     * @param roll the number rolled by the played.
     *
     * @param type the type of space landed on.
     */
    public void spaceAction(final Player currentPlayer, final SpaceType type, final Integer roll){
        switch (type){
            // Amount for landing on/passing home is added during the movement.
            case HOME, ROAD:
            default:
                break;
            case CONZONE:
                ConZone cz = new ConZone();
                Double fine = cz.calcFine(roll);
                currentPlayer.removeFunds(fine);
        }
    }
}
