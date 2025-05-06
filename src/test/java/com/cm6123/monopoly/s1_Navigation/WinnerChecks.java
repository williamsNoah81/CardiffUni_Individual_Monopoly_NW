package com.cm6123.monopoly.s1_Navigation;

import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.Winner;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WinnerChecks {

    @Test
    public void shouldReturnCorrectNameAsWinner(){
        String[] players = {"John", "Paul", "George", "Ringo"};
        PlayerSet ps = new PlayerSet(4, 2, players);
        ps.makePlayerList();
        List<Player> playerList = ps.getSetOfPlayers();
        playerList.get(2).moveSpaces(12,10);
        Winner w = new Winner(playerList);

        assertEquals("George", w.findWinner());
    }
}
