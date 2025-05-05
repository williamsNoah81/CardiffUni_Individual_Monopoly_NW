package com.cm6123.monopoly.game;


import java.util.ArrayList;
import java.util.List;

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
    private List<Player> setOfPlayers = new ArrayList<>();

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
     * @return the list of players.
     */
    public List<Player> makePlayerList(){
        for (int i = 0; i < playerOrder.length; i++) {
            setOfPlayers.add(new Player(playerOrder[i]));
        }
        return setOfPlayers;
    }

    /**
     * Gets the list of the players in the game.
     * @return the list of players
     */
    public List<Player> getSetOfPlayers() {
        return setOfPlayers;
    }

    /**
     * Changes the turn to the next player.
     *
     * @param playerSet the set of players. Must have players in the list.
     *
     * @return a message for the players.
     */
    public String nextPlayer(final List<Player> playerSet){
        boolean missTurnsFlag = true;
        String message = "";
        try{
            while (missTurnsFlag){
                if (currentPlayerIndex + 1 == numberOfPlayers){
                    currentPlayerIndex = 0;
                    currentTurn += 1;
                } else {
                    currentPlayerIndex += 1;
                }

                if (playerSet.get(currentPlayerIndex).getBankrupt()){
                    playerSet.remove(playerSet.get(currentPlayerIndex));
                }

                if (playerSet.get(currentPlayerIndex).hasMissingTurns()){
                    playerSet.get(currentPlayerIndex).addMissingTurns(-1);
                    message += "\n" + playerSet.get(currentPlayerIndex).getName()
                            + "'s turn has been skipped";
                } else {
                    missTurnsFlag = false;
                }
            }
        } catch (java.lang.IndexOutOfBoundsException e){
            message = "No players remaining";
            Winner w = new Winner(playerSet);
            message = message + "\n" + w.findWinner();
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
