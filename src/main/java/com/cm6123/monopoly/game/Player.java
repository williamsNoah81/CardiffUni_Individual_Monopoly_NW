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
     * Whether the player is bankrupt.
     */
    private Boolean isBankrupt;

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
        this.isBankrupt = false;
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
            Double amount = passHome();
            message ="After a roll of " + roll
                    + ",\nYou have passed Home, by landing on space "
                    + position + " and you have collected £" + amount;
        }
        return message;
    }

    /**
     * Adds the required funds when passing home.
     *
     * @return the amount of money gained.
     */
    public Double passHome(){
        Double allRent = 0.00;
        for (int i = 0; i < ownedProperties.size(); i++) {
            Double tempAmount = ownedProperties.get(i).getRent() * 0.01;
            allRent += tempAmount;
        }
        addFunds(200.00 + allRent);
        return 200.00 + allRent;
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
     *
     * @return a message to the user
     */
    public String removeFunds(final Double amount){
        Property tempProp;
        StringBuilder message = new StringBuilder();
        if (balance < amount && ownedProperties.isEmpty()){
            isBankrupt = true;
            message.append("\n").append(name).append(" is now bankrupt and out of the game");
        } else if (balance < amount && !ownedProperties.isEmpty()) {
            balance -= amount;
            do {
                tempProp = ownedProperties.get(0);
                if (ownedProperties.size() > 1){
                    for (int i = 0; i < ownedProperties.size() - 1; i++) {
                        if (ownedProperties.get(i).getPrice() < ownedProperties.get(i + 1).getPrice()){
                            tempProp = ownedProperties.get(i + 1);
                        }
                    }
                }
                tempProp.removeOwner();
                ownedProperties.remove(tempProp);
                balance += tempProp.getPrice()/2;
                message.append("\nDue to lack of funds, ").append(tempProp.getName()).append(" was sold");
            } while (balance <= 0 && !ownedProperties.isEmpty());
            if (balance <= 0){
                isBankrupt = true;
                message.append("\n").append(name).append(" is now bankrupt and out of the game");
            }
        } else {
            balance -= amount;
        }
        return message.toString();
    }

    /**
     * Adds the desired amount of turns to miss.
     *
     * @param amount the amount to be added. Amount must be positive.
     */
    public void addMissingTurns(final Integer amount){

        this.missingTurns += amount;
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

    /**
     * Gets the isBankrupt variable.
     *
     * @return whether the player is bankrupt
     */
    public Boolean getBankrupt() {
        return isBankrupt;
    }
}
