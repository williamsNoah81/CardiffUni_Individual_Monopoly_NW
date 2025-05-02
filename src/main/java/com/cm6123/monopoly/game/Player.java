package com.cm6123.monopoly.game;


import com.cm6123.monopoly.spaces.Property;

import java.util.ArrayList;
import java.util.List;

public class Player {
    /**
     * The name of the player.
     */
    private final String name;

    /**
     * The position of the player on the board.
     */
    private Integer position;

    /**
     * The balance of the player.
     */
    private double balance;

    /**
     * The number of turns that a player will miss.
     */
    private Integer missingTurns;

    /**
     * A list of all owned properties.
     */
    private List<Property> ownedProperties = new ArrayList<>();

    /**
     * Construct a player with the given name at the starting space of 1.
     *
     * @param playerName the name of this player.
     */
    public Player(final String playerName){
        this.name = playerName;
        this.position = 1;
        this.balance = 1000.00;
        this.missingTurns = 0;
    }

    /**
     * Gets the player's name.
     *
     * @return the name of the player.
     */
    public String getName(){
        return name;
    }

    /**
     * Gets the player's position.
     *
     * @return the position of the player.
     */
    public Integer getPosition(){
        return position;
    }

    /**
     * Gets the balance's name.
     *
     * @return the balance of the player.
     */
    public double getBalance(){
        return balance;
    }

    /**
     * Moves the player to a new space after a roll.
     *
     * @param roll the number of spaces that the player will move.
     * @param boardSize the size of the game board.
     *
     * @return a message for the user.
     */
    public String moveSpaces(final Integer roll, final Integer boardSize){
        Integer tempPos = position + roll;
        String message = "After a roll of " + roll
                + ",\nYou have moved to space " + tempPos;
        if (tempPos <= boardSize){
            position = tempPos;
        } else {
            // makes the position repeat through the board.
            position = tempPos - boardSize;
            // £200 for landing on go or passing.
            passHome();
            message ="After a roll of " + roll
                    + ",\nYou have passed Home, by landing on space "
                    + tempPos + " and you have collected £200";
        }
        return message;
    }

    /**
     * Adds the required funds when passing home.
     */
    public void passHome(){
        Double allRent = 0.00;
        for (int i = 0; i < ownedProperties.size(); i++) {
            Double tempAmount = ownedProperties.get(i).getRent() * 0.01;
            allRent += tempAmount;
        }
        addFunds(200.00 + allRent);
    }

    /**
     * Adds the desired amount ot the balance.
     *
     * @param amount the amount to be added.
     */
    public void addFunds(final Double amount){
        balance += amount;
    }

    /**
     * Removes the desired amount ot the balance.
     *
     * @param amount the amount to be removed.
     */
    public void removeFunds(final Double amount){
        balance -= amount;
    }

    /**
     * Adds the desired amount of turns to miss.
     *
     * @param amount the amount to be added.
     */
    public void addMissingTurns(final Integer amount){
        missingTurns += amount;
    }

    /**
     * Returns whether the player has turns to miss.
     *
     * @return whether the player has missingTurns.
     */
    public Boolean hasMissingTurns(){
        return missingTurns > 0;
    }

    /**
     * Adds the purchased property to the list of owned properties.
     *
     * @param theProperty the property to be added.
     */
    public void addPropertyOwnership(final Property theProperty){
        ownedProperties.add(theProperty);
    }

    /**
     * Gets the list of owned properties.
     *
     * @return the player's owned properties
     */
    public List<Property> getOwnedProperties() {
        return ownedProperties;
    }
}
