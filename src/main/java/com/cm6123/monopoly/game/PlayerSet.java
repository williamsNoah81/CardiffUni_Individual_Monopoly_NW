package com.cm6123.monopoly.game;


public class PlayerSet {

    /**
     * The number of players in the game.
     */
    private final Integer numberOfPlayers;
    /**
     * The order of players.
     */
    private final String[] playerOrder;
    /**
     * The index of the current player.
     */
    private Integer currentPlayerIndex;
    /**
     * The number of the current turn.
     */
    private Integer currentTurn;
    /**
     * The total number of turns.
     */
    private final Integer numberOfTurns;

    /**
     * Construct a player set with the given number of players.
     *
     * @param playerNum the number of players
     *
     * @param turnNum the number of turns
     *
     * @param players an array of the player names
     */
    public PlayerSet(final Integer playerNum, final Integer turnNum, final String[] players){
        numberOfPlayers = playerNum;
        numberOfTurns = turnNum;
        playerOrder = players;
        currentPlayerIndex = 0;
        currentTurn = 1;
    }

    /**
     * Creates an array of players in order of creation.
     *
     * @return the array of players.
     */
    public Player[] getPlayers(){
        Player[] setOfPlayers = new Player[numberOfPlayers];
        for (int i = 0; i < playerOrder.length; i++) {
            setOfPlayers[i] = new Player(playerOrder[i]);
        }
        return setOfPlayers;
    }

    /**
     * Changes the turn to the next player.
     */
    public void nextPlayer(){
        if (currentPlayerIndex + 1 == numberOfPlayers){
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

    /**
     * Gets the current turn.
     *
     * @return the number of the turn.
     */
    public Integer getTurn(){
        return currentTurn;
    }

    /**
     * Gets the index of the current player.
     *
     * @return the index of the player.
     */
    public Integer getPlayerTurn(){
        return currentPlayerIndex;
    }
}
