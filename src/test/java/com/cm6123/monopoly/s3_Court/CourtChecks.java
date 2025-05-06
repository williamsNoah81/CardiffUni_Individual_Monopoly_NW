package com.cm6123.monopoly.s3_Court;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Court;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourtChecks {

    @Test
    public void shouldReturnHasNoMissingTurns(){
        Player p1 = new Player("John");

        assertEquals(false,p1.hasMissingTurns());
    }
    @Test
    public void shouldReturnHasMissingTurns(){
        Court co = new Court();
        Player p1 = new Player("John");
        co.juryDuty(p1);
        assertEquals(true,p1.hasMissingTurns());
    }

    @Test
    public void shouldReturn100moreBalance(){
        Court co = new Court();
        Player p1 = new Player("John");
        co.juryDuty(p1);
        assertEquals(1100.00,p1.getBalance());
    }
}
