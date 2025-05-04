package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Player;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerChecks {

    @Test
    public void shouldReturnNameJohn(){
        Player p = new Player("John");
        String name = p.getName();

        assertEquals("John", name);
    }


    private static Stream<Arguments> provideRollsAndPositionsOneRoll(){
        return Stream.of(
                Arguments.of(10,2,3),
                Arguments.of(10,10,1)
        );
    }

    @ParameterizedTest
    @MethodSource("provideRollsAndPositionsOneRoll")
    public void shouldReturnCorrectPositionAfterOneMove(Integer boardlength, Integer roll, Integer expectedPos){
        // given
        Player p = new Player("John");
        // when
        p.moveSpaces(roll, boardlength);
        Integer pos = p.getPosition();
        // then
        assertEquals(expectedPos, pos);
    }

    private static Stream<Arguments> provideRollsAndPositionsTwoRolls(){
        return Stream.of(
                Arguments.of(10,2,2,5),
                Arguments.of(10,5,5,1)
        );
    }

    @ParameterizedTest
    @MethodSource("provideRollsAndPositionsTwoRolls")
    public void shouldReturnCorrectPositionAfterTwoMove(Integer boardlength, Integer rollOne, Integer rollTwo, Integer expectedPos){
        // given
        Player p = new Player("John");
        // when
        p.moveSpaces(rollOne, boardlength);
        p.moveSpaces(rollTwo, boardlength);
        Integer pos = p.getPosition();
        // then
        assertEquals(expectedPos, pos);
    }

    @Test
    public void shouldReturnPosition1(){
        Player p = new Player("John");
        Integer pos = p.getPosition();

        assertEquals(1, pos);
    }

    @Test
    public void shouldReturn900AfterRemoving100(){
        Player p = new Player("John");
        p.removeFunds(100.00);
        Double bal = p.getBalance();

        assertEquals(900.00, bal);
    }

    @Test
    public void shouldReturn1100AfterAdding100(){
        Player p = new Player("John");
        p.addFunds(100.00);
        Double bal = p.getBalance();

        assertEquals(1100.00, bal);
    }

    @Test
    public void shouldTrueAfterAddingMissingTurns(){
        Player p = new Player("John");
        p.addMissingTurns(2);

        assertEquals(true, p.hasMissingTurns());
    }
}
