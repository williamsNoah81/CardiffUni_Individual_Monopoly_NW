package com.cm6123.monopoly.s6_Bankruptcy;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerSetBankrupt {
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
