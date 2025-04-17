package com.cm6123.monopoly.game;

import java.util.ArrayList;


public class PlayerSet {

    /**
     * The number of players in the game.
     */
    private final Integer numberOfPlayers;
    /**
     * The order of players.
     */
    private ArrayList<String> playerOrder = new ArrayList<String>();
    /**
     * The index of the current player.
     */
    private Integer currentPlayerIndex;
    /**
     * The number of the current turn.
     */
    private Integer currentTurn;
    /**
     * The total number of turn.
     */
    private final Integer numberOfTurns;

    /**
     * Constrict a player set with the given number of players.
     *
     * @param playerNum the number of players
     *
     * @param turnNum the number of turns
     *
     * @param playerNames an array of the player names
     */
    public PlayerSet(final Integer playerNum,final Integer turnNum, final ArrayList<String> playerNames){
        numberOfPlayers = playerNum;
        numberOfTurns = turnNum;
        playerOrder = playerNames;
        currentPlayerIndex = 0;
        currentTurn = 1;
    }

    /**
     * Changes the turn to the next player.
     */
    public void nextPlayer(){
        if (currentPlayerIndex == numberOfPlayers){
            currentPlayerIndex = 0;
            currentTurn += 1;
        } else {
            currentPlayerIndex += 1;
        }
    }

    /**
     * Changes the turn to the next player.
     *
     * @return whether the current turn is above the maximum.
     */
    public Boolean isGameOver(){
        return currentTurn > numberOfTurns;
    }
}
