package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.spaces.Property;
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
    public void shouldReturnTrueAfterAddingMissingTurns(){
        Player p = new Player("John");
        p.addMissingTurns(2);

        assertEquals(true, p.hasMissingTurns());
    }

    @Test
    public void shouldReturnTrueAfterLosingAllMoneyAndNoProperties(){
        Player p = new Player("John");
        p.removeFunds(1001.00);

        assertEquals(true, p.getBankrupt());
    }

    @Test
    public void shouldReturnFalseAfterGoingTo0(){
        Player p = new Player("John");
        p.removeFunds(1000.00);

        assertEquals(false, p.getBankrupt());
    }

    @Test
    public void shouldReturnFalseAfterSellingProperty(){
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        pr.buyProperty(p);
        p.removeFunds(910.00);

        assertEquals(false, p.getBankrupt());
    }

    @Test
    public void shouldReturnTrueAfterSellingProperty(){
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        pr.buyProperty(p);
        p.removeFunds(960.00);

        assertEquals(true, p.getBankrupt());
    }

    @Test
    public void shouldReturnTrueAfterSellingProperties() {
        Player p = new Player("John");
        Property pr = new Property("ABC", 100.00, 10.00);
        Property pr2 = new Property("XYZ", 100.00, 10.00);
        pr.buyProperty(p);
        pr2.buyProperty(p);
        p.removeFunds(920.00);

        assertEquals(true, p.getBankrupt());
    }
}
