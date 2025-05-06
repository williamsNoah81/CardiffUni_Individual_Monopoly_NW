package com.cm6123.monopoly.s2_Congestion;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.ConZone;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameBoardCZ {
    @Test
    public void shouldHaveThreeConZoneSpaces(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Integer count = 0;
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i + 1).getType().equals(SpaceType.CONZONE)) {
                count++;
            }
        }
        assertEquals(3,count);
    }

    @Test
    public void shouldRemoveRequiredFundsForConZone(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        board.put(3,new ConZone());
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.CONZONE,2);
        assertEquals(980.00, p1.getBalance());
    }
}
