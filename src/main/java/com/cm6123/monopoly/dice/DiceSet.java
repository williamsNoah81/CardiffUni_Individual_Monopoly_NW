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
     *
     * @param thisDie the die that will be rolled.
     */
    public DiceSet(final Dice thisDie){
        numberOfDice = 2;
        theDiceToRoll = thisDie;
    }

    /**
     * Rolls two dice to get the roll.
     *
     * @return the final roll as an integer.
     */
    public Integer roll(){
        Integer roll = 0;
        for (int i = 0; i < numberOfDice; i++) {
            roll = roll + theDiceToRoll.roll();
        }
        return roll;
    }
}
