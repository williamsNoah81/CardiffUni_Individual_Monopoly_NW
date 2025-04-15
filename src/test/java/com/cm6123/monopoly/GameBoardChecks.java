package com.cm6123.monopoly;

import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.SpaceType;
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
        HashMap<Integer, SpaceType> board = gb.getBoard();

        assertEquals(16,board.size());
    }

    @Test
    public void shouldHaveHomeFirstSpace(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, SpaceType> board = gb.getBoard();

        assertEquals(SpaceType.HOME,board.get(1));
    }

    private static Stream<Arguments> provideSpaceType(){
        return Stream.of(
                Arguments.of(SpaceType.HOME, 1),
                Arguments.of(SpaceType.ROAD, 2),
                Arguments.of(SpaceType.ROAD, 16)
        );
    }

    @ParameterizedTest
    @MethodSource("provideSpaceType")
    public void shouldReturnCorrectSpaceType(SpaceType type, Integer space){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, SpaceType> board = gb.getBoard();

        assertEquals(type,board.get(space));
    }
}
