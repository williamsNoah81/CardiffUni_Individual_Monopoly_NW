package com.cm6123.monopoly.s4_Purchase;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameBoardPurchase {
    @Test
    public void shouldReturnListOf1Length(){
        GameBoard gb = new GameBoard(16);
        gb.addProperty("abc",100.00,10.00);

        assertEquals(1,gb.getPropertyNames().size());
    }

    @Test
    public void shouldHaveFourPropertySpaces(){
        GameBoard gb = new GameBoard(16);

        gb.addProperty("Old Kent Road", 60.00, 5.00);
        gb.addProperty("Euston Road", 100.00, 10.00);
        gb.addProperty("Whitehall", 140.00, 15.00);
        gb.addProperty("Fleet Street", 220.00, 20.00);

        HashMap<Integer, Space> board = gb.getBoard();
        Integer count = 0;
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i + 1).getType().equals(SpaceType.PROPERTY)) {
                count++;
            }
        }
        assertEquals(4,count);
    }

    @Test
    public void shouldReturnCorrectBalanceAfterBuyingProperty(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        board.put(3,new Property("Old Kent Road", 60.00, 5.00));
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        assertEquals(940.00, p1.getBalance());
    }

    @Test
    public void shouldReturnCorrectOwnerAfterBuyingProperty(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        assertEquals("John", pr.getOwner().getName());
    }
}
