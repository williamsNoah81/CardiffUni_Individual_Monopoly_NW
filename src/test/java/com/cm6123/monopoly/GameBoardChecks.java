package com.cm6123.monopoly;

import com.cm6123.monopoly.dice.DiceSet;
import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.spaces.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class GameBoardChecks {

    @Test
    public void shouldReturnBoardOf16Length(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        assertEquals(16,board.size());
    }

    @Test
    public void shouldHaveHomeFirstSpace(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        assertEquals(SpaceType.HOME,board.get(1).getType());
    }

    private static Stream<Arguments> provideSpaceType(){
        return Stream.of(
                Arguments.of(SpaceType.HOME, 1)
//                Arguments.of(SpaceType.ROAD, 2)

        );
    }

    @ParameterizedTest
    @MethodSource("provideSpaceType")
    public void shouldReturnCorrectSpaceType(SpaceType type, Integer space){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        assertEquals(type,board.get(space).getType());
    }

    @Test
    public void shouldHaveThreeConZoneSpaces(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Integer count = 0;
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i + 1).getType().equals(SpaceType.CONZONE)) {
                count++;
            }
        }
        assertEquals(3,count);
    }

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
    public void shouldReturnListOf1Length(){
        GameBoard gb = new GameBoard(16);
        gb.addProperty("abc",100.00,10.00);

        assertEquals(1,gb.getPropertyNames().size());
    }

    @Test
    public void shouldHaveFourPropertySpaces(){
        GameBoard gb = new GameBoard(16);

        gb.addProperty("Old Kent Road", 60.00, 5.00);
        gb.addProperty("Euston Road", 100.00, 10.00);
        gb.addProperty("Whitehall", 140.00, 15.00);
        gb.addProperty("Fleet Street", 220.00, 20.00);

        HashMap<Integer, Space> board = gb.getBoard();
        Integer count = 0;
        for (int i = 0; i < board.size(); i++) {
            if (board.get(i + 1).getType().equals(SpaceType.PROPERTY)) {
                count++;
            }
        }
        assertEquals(4,count);
    }

    @Test
    public void shouldRemoveRequiredFundsForConZone(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        board.put(3,new ConZone());
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.CONZONE,2);
        assertEquals(980.00, p1.getBalance());
    }

    @Test
    public void shouldReturnCorrectBalanceAfterBuyingProperty(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();

        board.put(3,new Property("Old Kent Road", 60.00, 5.00));
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        assertEquals(940.00, p1.getBalance());
    }

    @Test
    public void shouldReturnCorrectOwnerAfterBuyingProperty(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        assertEquals("John", pr.getOwner().getName());
    }

    @Test
    public void shouldReturnBalanceAfterRemovingRentCost(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");
        Player p2 = new Player("Paul");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        gb.spaceAction(3,p2,SpaceType.PROPERTY,2);
        assertEquals(995, p2.getBalance());
    }

    @Test
    public void shouldReturnBalanceAfterAddingRentCost(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Property pr = new Property("Old Kent Road", 60.00, 5.00);

        board.put(3, pr);
        Player p1 = new Player("John");
        Player p2 = new Player("Paul");

        gb.spaceAction(3,p1,SpaceType.PROPERTY,2);
        gb.spaceAction(3,p2,SpaceType.PROPERTY,2);
        assertEquals(945, p1.getBalance());
        // 945 = 1000 - 60(the cost of the property) + 5(the rent money)
    }

    @Test
    public void shouldSkipPlayerOnesTurns(){
        GameBoard gb = new GameBoard(16);
        HashMap<Integer, Space> board = gb.getBoard();
        Court co = new Court();

        // resets the board to Roads
        for (int i = 0; i < board.size(); i++) {
            gb.editSpace(i, SpaceType.ROAD);
        }

        gb.editSpace(3,SpaceType.COURT);
        Player p1 = new Player("John");
        Player p2 = new Player("Paul");
        String[] players = {"John","Paul"};
        PlayerSet ps = new PlayerSet(2, 5, players);
        ps.makePlayerList();
        List<Player> playerList = ps.getSetOfPlayers();

        DiceSet mockDiceSet = mock(DiceSet.class);
        when(mockDiceSet.roll()).thenReturn(3);

        p1.moveSpaces(2,16);
        gb.spaceAction(3,p1,SpaceType.COURT,2);
        ps.nextPlayer();

        while (!ps.isGameOver()) {
            Player tempPlayer = playerList.get(ps.getPlayerTurn());
            Integer thisRoll = mockDiceSet.roll();
            gb.spaceAction(tempPlayer.getPosition(),
                    tempPlayer, SpaceType.ROAD, thisRoll);
            tempPlayer.moveSpaces(thisRoll,16);
            ps.nextPlayer();
        }

        assertEquals(5, p1.getPosition());
    }
}
