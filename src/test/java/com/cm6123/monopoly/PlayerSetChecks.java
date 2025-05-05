package com.cm6123.monopoly;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.spaces.Space;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerSetChecks {

    @Test
    public void shouldEqual1AfterNewTurn(){
        String[] players = {"John", "Paul"};
        PlayerSet ps = new PlayerSet(2, 3, players);
        List<Player> playerList = ps.makePlayerList();
        ps.nextPlayer(playerList);

        assertEquals(1, ps.getPlayerTurn());
    }

    @Test
    public void shouldEqual2AfterTwoNewTurns(){
        String[] players = {"John", "Paul", "George"};
        PlayerSet ps = new PlayerSet(3, 3, players);
        List<Player> playerList = ps.makePlayerList();
        ps.nextPlayer(playerList);
        ps.nextPlayer(playerList);

        assertEquals(2, ps.getPlayerTurn());
    }

    @Test
    public void shouldEqual0AfterResetOnNewTurn(){
        String[] players = {"John", "Paul"};
        PlayerSet ps = new PlayerSet(2, 3, players);
        List<Player> playerList = ps.makePlayerList();
        ps.nextPlayer(playerList);
        ps.nextPlayer(playerList);

        assertEquals(0, ps.getPlayerTurn());
    }

    @Test
    public void ShouldEndGameAfterTwoTurns(){
        String[] players = {"John", "Paul"};
        PlayerSet ps = new PlayerSet(2, 2, players);
        List<Player> playerList = ps.makePlayerList();
        for (int i = 0; i < 4; i++) {
            ps.nextPlayer(playerList);
        }

        assertEquals(true, ps.isGameOver());
    }

    @Test
    public void shouldReturnCorrectNamesFromPlayerSet(){
        String[] players = {"John", "Paul", "George", "Ringo"};
        PlayerSet ps = new PlayerSet(4, 2, players);
        ps.makePlayerList();

        assertEquals("George", ps.getSetOfPlayers().get(2).getName());
    }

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
        // 945 = 1000 - 60(the cost of the property) + 5(the rent money)
    }

    @Test
    public void shouldReturnListOfTwoSize(){
        String[] names = {"a","b","c"};
        PlayerSet ps = new PlayerSet(3,4,names);
        List<Player> players = ps.makePlayerList();
        players.get(1).removeFunds(1001.00);
        ps.nextPlayer(players);

        assertEquals(2, ps.getSetOfPlayers().size());
    }

    @Test
    public void shouldThrowExceptionAndReturnMessage(){
        String[] names = {"a"};
        PlayerSet ps = new PlayerSet(3,4,names);
        List<Player> players = ps.makePlayerList();
        players.get(0).removeFunds(1001.00);
        String mes = ps.nextPlayer(players);

        assertEquals("No players remaining\na", mes);
    }
}