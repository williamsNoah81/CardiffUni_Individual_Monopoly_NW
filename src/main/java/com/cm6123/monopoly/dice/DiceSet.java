package com.cm6123.monopoly.dice;

public class DiceSet {

    /**
     * The number of dice to roll.
     */
    private final Integer numberOfDice;
    /**
     * The dice that will be rolled.
     */
    private final Dice theDiceToRoll;

    /**
     * Construct a DiceSet with two dice.
     */
    public DiceSet(){
        numberOfDice = 2;
        theDiceToRoll = new Dice(6);
    }

    /**
     * Rolls two dice to get the roll.
     *
     * @return the final roll as an integer.
     */
    public Integer roll(){
        Integer roll = 0;
        for (int i = 0; i < numberOfDice - 1; i++) {
            roll = roll + theDiceToRoll.roll();
        }
        return roll;
    }
}
