package com.cm6123.monopoly;

import com.cm6123.monopoly.dice.DiceSet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiceSetChecks {

    @Test
    public void shouldReturnIntegerBetween2and12(){
        DiceSet ds = new DiceSet();
        Integer roll = ds.roll();

        assertTrue(roll <= 12 && roll >= 2);
    }
}
