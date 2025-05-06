package com.cm6123.monopoly.s3_Court;

import com.cm6123.monopoly.game.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerCourt {
    @Test
    public void shouldReturnTrueAfterAddingMissingTurns(){
        Player p = new Player("John");
        p.addMissingTurns(2);

        assertEquals(true, p.hasMissingTurns());
    }
}
