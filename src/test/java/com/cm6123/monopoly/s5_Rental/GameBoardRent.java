package com.cm6123.monopoly.s5_Rental;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameBoardRent {
    @Test
    public void shouldReturnBalanceAfterRemovingRentCost(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");
        Player p2 = new Player("Paul");

        gb.spaceAction(3,p1, SpaceType.PROPERTY,2);
        gb.spaceAction(3,p2,SpaceType.PROPERTY,2);
        assertEquals(995, p2.getBalance());
    }

    @Test
    public void shouldReturnBalanceAfterAddingRentCost(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");
        Player p2 = new Player("Paul");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        gb.spaceAction(3,p2,SpaceType.PROPERTY,2);
        assertEquals(945, p1.getBalance());
        // 945 = 1000 - 60(the cost of the property) + 5(the rent money)
    }
}
