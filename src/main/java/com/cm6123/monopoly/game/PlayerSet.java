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
     * The set of players.
     */
    private Player[] setOfPlayers;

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
    public Player[] makePlayerList(){
        setOfPlayers = new Player[numberOfPlayers];
        for (int i = 0; i < playerOrder.length; i++) {
            setOfPlayers[i] = new Player(playerOrder[i]);
        }
        return setOfPlayers;
    }

    /**
     * Gets the list of the players in the game.
     * @return the set of players
     */
    public Player[] getSetOfPlayers() {
        return setOfPlayers;
    }

    /**
     * Changes the turn to the next player.
     *
     * @return a message for the players.
     */
    public String nextPlayer(){
        Boolean missTurnsFlag = true;
        String message = "";
        while (missTurnsFlag){
            if (currentPlayerIndex + 1 == numberOfPlayers){
                currentPlayerIndex = 0;
                currentTurn += 1;
            } else {
                currentPlayerIndex += 1;
            }

            if (setOfPlayers[currentPlayerIndex].hasMissingTurns()){
                setOfPlayers[currentPlayerIndex].addMissingTurns(-1);
                message += setOfPlayers[currentPlayerIndex].getName()
                        + "'s turn has been skipped";
            } else {
                missTurnsFlag = false;
            }
        }
        return message;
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
