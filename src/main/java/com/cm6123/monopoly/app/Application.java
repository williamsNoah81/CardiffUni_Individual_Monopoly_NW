package com.cm6123.monopoly.app;

import com.cm6123.monopoly.dice.Dice;
import com.cm6123.monopoly.dice.DiceSet;
import com.cm6123.monopoly.game.GameBoard;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.PlayerSet;
import com.cm6123.monopoly.game.Welcome;
import com.cm6123.monopoly.game.Winner;
import com.cm6123.monopoly.spaces.Property;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Scanner;


public final class Application {
    /**
     * Create a logger for the class.
     */
    private static Logger logger = LoggerFactory.getLogger(Application.class);


    private Application() {
    }

    /**
     * main entry point.  If args provided, result is displayed and program exists. Otherwise, user is prompted for
     * input.
     *
     * @param args command line args.
     */
    public static void main(final String[] args) {


        logger.info("Application Started with args:{}", String.join(",", args));

        // Create a new instance of the Welcome class. This is an example of
        // how the UI gives and takes information from the game.

        Welcome welcome = new Welcome();

        // Print the welcome message to the console. The content comes from the game package.
        System.out.println(welcome.welcomeMessage());
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of Players (between 2 and 10)");
        Integer playersNum = sc.nextInt();
        sc.nextLine();
        String[] playerNames = new String[playersNum];

        for (int i = 0; i < playersNum; i++) {
            String tempNum = Integer.toString(i + 1);
            System.out.println("Please enter the name of player " + tempNum);
            String tempName = sc.nextLine();

            playerNames[i] = tempName;
        }
        System.out.println("How many turns would you like to play?");
        Integer turnNum = sc.nextInt();

        PlayerSet ps = new PlayerSet(playersNum, turnNum, playerNames);
        ps.makePlayerList();
        List<Player> players = ps.getSetOfPlayers();

        System.out.println("How many spaces would you like on the board?");
        Integer spaceNum = sc.nextInt();
        sc.nextLine();

        GameBoard gb = new GameBoard(spaceNum);
        // creating potential properties
        gb.addProperty("Old Kent Road", 60.00, 5.00);
        gb.addProperty("Euston Road", 100.00, 10.00);
        gb.addProperty("Whitehall", 140.00, 15.00);
        gb.addProperty("Fleet Street", 220.00, 20.00);
        gb.addProperty("Leicester Square", 260.00, 25.00);
        gb.addProperty("Mayfair", 400.00, 35.00);
        HashMap<Integer, Space> board = gb.getBoard();

        DiceSet dice = new DiceSet(new Dice(6));

//      The main game loop, which will end when all turns are completed.
        while (!ps.isGameOver()){
            Player tempPlayer = players.get(ps.getPlayerTurn());
            logger.info("new turn loop");
            System.out.println("Turn " + ps.getTurn()
                    + "\n" + tempPlayer.getName() + ", enter to roll");
            sc.nextLine();
            Integer thisRoll = dice.roll();
            System.out.println(tempPlayer.moveSpaces(thisRoll, spaceNum));
            Space thisSpace = board.get(tempPlayer.getPosition());
            System.out.println("Before actions, " + tempPlayer.getName()
                    + " had £" + tempPlayer.getBalance());
            if (thisSpace.getType().equals(SpaceType.PROPERTY)){
                Property thisProp = (Property)thisSpace;
                if (thisProp.getHasOwner()){
                    System.out.println("You have landed on " + thisProp.getName()
                    + "\nIt is owned by " + thisProp.getOwner().getName()
                    + ", You must pay them £" + thisProp.getRent());
                    // Action made here
                    System.out.println(gb.spaceAction(tempPlayer.getPosition(),
                            tempPlayer, thisSpace.getType(), thisRoll));
                } else {
                    System.out.println("You have landed on " + thisProp.getName()
                            + "\nIt costs £" + thisProp.getPrice() + ", would you like to purchase it? y/n");
                    String ans = sc.nextLine();
                    if (ans.equals("y")) {
                        // Action made here
                        System.out.println(gb.spaceAction(tempPlayer.getPosition(),
                                tempPlayer, thisSpace.getType(), thisRoll));
                        System.out.println("You now own " + thisProp.getName());
                    } else {
                        System.out.println("You did not purchase " + thisProp.getName());
                    }
                }
            } else {
                // Action made here
                System.out.println(gb.spaceAction(tempPlayer.getPosition(),
                        tempPlayer, thisSpace.getType(), thisRoll));
            }
            System.out.println("After actions, " + tempPlayer.getName()
                    + " now has £" + tempPlayer.getBalance());
            System.out.println(ps.nextPlayer());
        }
        Winner w = new Winner(players);
        System.out.println("Game Over!"
        + "\nThe Winner is " + w.findWinner());
        logger.info("Application closing");
    }


}
