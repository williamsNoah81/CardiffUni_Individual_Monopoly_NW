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
     * Constrict a player set with the given number of players.
     *
     * @param playerNum
     *
     * @param playerNames
     */
    public PlayerSet(final Integer playerNum, final ArrayList<String> playerNames){
        numberOfPlayers = playerNum;
        playerOrder = playerNames;
    }
}
