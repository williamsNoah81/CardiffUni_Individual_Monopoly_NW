package com.cm6123.monopoly.s2_Congestion;


import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.ConZone;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConZoneChecks {

    @Test
    public void shouldRemoveRequiredFunds(){
        ConZone cz = new ConZone();
        Player p1 = new Player("John");
        cz.finePlayer(2,p1);

        assertEquals(980.00, p1.getBalance());
    }
}
