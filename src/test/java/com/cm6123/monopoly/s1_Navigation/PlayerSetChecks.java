package com.cm6123.monopoly.s1_Navigation;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import org.junit.jupiter.api.Test;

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
}