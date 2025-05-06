package com.cm6123.monopoly.s3_Court;

import com.cm6123.monopoly.dice.DiceSet;
import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GameBoardCourt {
    @Test
    public void shouldHaveOneCourtSpace(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Integer count = 0;
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i + 1).getType().equals(SpaceType.COURT)) {
                count++;
            }
        }
        assertEquals(1,count);
    }

    @Test
    public void shouldSkipPlayerOnesTurns(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        // resets the board to Roads
        for (int i = 1; i < board.size(); i++) {
            gb.editSpace(i, SpaceType.ROAD);
        }

        gb.editSpace(3,SpaceType.COURT);
        String[] players = {"John","Paul"};
        PlayerSet ps = new PlayerSet(2, 4, players);
        ps.makePlayerList();
        List<Player> playerList = ps.getSetOfPlayers();

        DiceSet mockDiceSet = mock(DiceSet.class);
        when(mockDiceSet.roll()).thenReturn(3);

        Player tempPlayer = playerList.get(0);
        tempPlayer.moveSpaces(2,16);
        gb.spaceAction(tempPlayer.getPosition(),playerList.get(0),SpaceType.COURT,2);
        ps.nextPlayer(playerList);

        while (!ps.isGameOver()) {
            tempPlayer = playerList.get(ps.getPlayerTurn());
            Integer thisRoll = mockDiceSet.roll();
            tempPlayer.moveSpaces(thisRoll,16);
            ps.nextPlayer(playerList);
        }

        assertEquals(6, playerList.get(0).getPosition());
    }
}
