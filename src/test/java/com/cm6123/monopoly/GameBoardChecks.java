package com.cm6123.monopoly;

import com.cm6123.monopoly.game.GameBoard;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameBoardChecks {


    @Test
    public void shouldReturnBoardOf16Length(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, String> board = gb.getBoard();

        assertEquals(16,board.size());
    }

    @Test
    public void shouldHaveHomeFirstSpace(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, String> board = gb.getBoard();

        assertEquals("Home",board.get(1));
    }
}
