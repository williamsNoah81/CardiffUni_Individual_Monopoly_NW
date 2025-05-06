package com.cm6123.monopoly.s3_Court;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.spaces.Space;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerSetCourt {
    @Test
    public void shouldReturn3AfterSkippingTwoOfFourTurns(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        String[] names = {"John","Paul"};

        PlayerSet ps = new PlayerSet(2,4,names);
        List<Player> playerList = ps.makePlayerList();
        playerList.get(0).addMissingTurns(2);

        while (!ps.isGameOver()){
            Player TempPlayer = playerList.get(ps.getPlayerTurn());
            TempPlayer.moveSpaces(1,16);
            ps.nextPlayer(playerList);
        }
        assertEquals(3, playerList.get(0).getPosition());
    }
}
