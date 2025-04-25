package com.cm6123.monopoly.game;

public class Winner {

    /**
     * The list of players.
     */
    private final Player[] players;
    /**
     * The name of the winner.
     */
    private String winName;
    /**
     * Constructor for the winner class.
     *
     * @param thePlayers the list of players.
     */
    public Winner(final Player[] thePlayers){
        players = thePlayers;
    }

    /**
     * Finds what player has the most money at the end of a game.
     *
     * @return the winner's name
     */
    public String findWinner(){
        winName = players[0].getName();
        for (int i = 0; i < players.length - 1; i++) {
            if (players[i].getBalance() < players[i + 1].getBalance()){
                winName = players[i + 1].getName();
            }
        }
        return winName;
    }
}
