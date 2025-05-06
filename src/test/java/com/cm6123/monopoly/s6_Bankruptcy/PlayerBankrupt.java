package com.cm6123.monopoly.s6_Bankruptcy;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerBankrupt {
    @Test
    public void shouldReturnTrueAfterLosingAllMoneyAndNoProperties(){
        Player p = new Player("John");
        p.removeFunds(1001.00);

        assertEquals(true, p.getBankrupt());
    }

    @Test
    public void shouldReturnFalseAfterGoingTo0(){
        Player p = new Player("John");
        p.removeFunds(1000.00);

        assertEquals(false, p.getBankrupt());
    }

    @Test
    public void shouldReturnFalseAfterSellingProperty(){
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        pr.buyProperty(p);
        p.removeFunds(910.00);

        assertEquals(false, p.getBankrupt());
    }

    @Test
    public void shouldReturnTrueAfterSellingProperty(){
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        pr.buyProperty(p);
        p.removeFunds(960.00);

        assertEquals(true, p.getBankrupt());
    }

    @Test
    public void shouldReturnTrueAfterSellingProperties() {
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        Property pr2 = new Property("XYZ", 100.00, 10.00);
        pr.buyProperty(p);
        pr2.buyProperty(p);
        p.removeFunds(920.00);

        assertEquals(true, p.getBankrupt());
    }
}
