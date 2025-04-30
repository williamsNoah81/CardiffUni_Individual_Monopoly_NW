package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PropertyChecks {
    @Test
    public void shouldReturnCorrectPrice(){
        Property pr = new Property("Place", 100.00, 10.00);
        assertEquals(100.00,pr.buyProperty(new Player("John")));
    }
    @Test
    public void shouldReturnCorrectOwner(){
        Property pr = new Property("Place", 100.00, 10.00);
        pr.buyProperty(new Player("John"));
        assertEquals("John",pr.getOwner().getName());
    }

    @Test
    public void shouldReturnNoOwner(){
        Property pr = new Property("Place", 100.00, 10.00);

        assertEquals(false,pr.getHasOwner());
    }

    @Test
    public void shouldReturnOwner(){
        Property pr = new Property("Place", 100.00, 10.00);
        pr.buyProperty(new Player("John"));
        assertEquals(true,pr.getHasOwner());
    }
}
