package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.List;

public class Winner {

    /**
     * The list of players.
     */
    private final List<Player> players = new ArrayList<>();
    /**
     * Constructor for the winner class.
     *
     * @param thePlayers the list of players.
     */
    public Winner(final List<Player> thePlayers){
        players.addAll(thePlayers);
    }

    /**
     * Finds what player has the most money at the end of a game.
     *
     * @return the winner's name
     */
    public String findWinner(){
        String winName = players.get(0).getName();
        for (int i = 0; i < players.size() - 1; i++) {
            if (players.get(i).getBalance() < players.get(i + 1).getBalance()){
                winName = players.get(i + 1).getName();
            }
        }
        return winName;
    }
}
