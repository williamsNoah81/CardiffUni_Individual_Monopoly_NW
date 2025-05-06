package com.cm6123.monopoly.s4_Purchase;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PropertyChecks {
    @Test
    public void shouldReturnCorrectBalance(){
        Property pr = new Property("Place", 100.00, 10.00);
        Player p1 = new Player("John");
        pr.buyProperty(p1);
        assertEquals(900.00,p1.getBalance());
    }
    @Test
    public void shouldReturnCorrectOwner(){
        Property pr = new Property("Place", 100.00, 10.00);
        pr.buyProperty(new Player("John"));
        assertEquals("John",pr.getOwner().getName());
    }

    @Test
    public void shouldReturnListOfOneLength(){
        Property pr = new Property("Place", 100.00, 10.00);
        Player p1 = new Player("John");
        pr.buyProperty(p1);
        assertEquals(1,p1.getOwnedProperties().size());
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

    @Test
    public void shouldReturnNoOwnerAfterRemoving(){
        Property pr = new Property("Place", 100.00, 10.00);
        pr.buyProperty(new Player("John"));
        pr.removeOwner();
        assertEquals(false,pr.getHasOwner());
    }
}
