package com.cm6123.monopoly.s1_Navigation;

import com.cm6123.monopoly.dice.Dice;
import com.cm6123.monopoly.dice.DiceSet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class DiceSetChecks {

    @Test
    public void shouldReturnIntegerBetween2and12(){
        DiceSet ds = new DiceSet(new Dice(6));
        Integer roll = ds.roll();

        assertTrue(roll <= 12 && roll >= 2);
    }

    @Test
    public void shouldReturn4AfterTwo2s(){
        Dice mockDice = mock(Dice.class);
        when(mockDice.roll()).thenReturn(2);

        DiceSet ds = new DiceSet(mockDice);
        Integer roll = ds.roll();

        assertEquals(4,roll);
    }
}
