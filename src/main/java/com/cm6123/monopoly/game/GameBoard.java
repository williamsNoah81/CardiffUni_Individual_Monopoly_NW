package com.cm6123.monopoly.game;

import com.cm6123.monopoly.spaces.ConZone;
import com.cm6123.monopoly.spaces.Home;
import com.cm6123.monopoly.spaces.Property;
import com.cm6123.monopoly.spaces.Road;
import com.cm6123.monopoly.spaces.Court;
import com.cm6123.monopoly.spaces.Space;
import com.cm6123.monopoly.spaces.SpaceType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class GameBoard {
    /**
     * The number of spaces on this board.
     */
    private final Integer spaces;
    /**
     * The board as a hashmap, with an integer (Square Number) indexing the space type.
     */
    private final HashMap<Integer, Space>  board = new HashMap<>();

    /**
     * All potential properties.
     */
    private final ArrayList<String> propertyNames = new ArrayList<>();

    /**
     * All prices of potential properties.
     */
    private final HashMap<String, Double> propertyPrices = new HashMap<>();

    /**
     * All prices of rent of potential properties.
     */
    private final HashMap<String, Double> propertyRent = new HashMap<>();

    /**
     * Construct a game board with the given number of spaces.
     *
     * @param numberOfSpaces the number of spaces that will be on the board. Min 7 spaces.
     */
    public GameBoard(final Integer numberOfSpaces){
        if (numberOfSpaces < 7){
            this.spaces = 7;
        } else {
            this.spaces = numberOfSpaces;
        }
    }

    /**
     * Generate a game board with the given number of spaces, starting with a Home square.
     *
     * @return the HashMap of the game board.
     */
    public HashMap<Integer, Space> getBoard(){
        board.put(1,new Home());
        for (int i = 1; i < spaces; i++) {
                board.put(i + 1, new Road());
        }
        addConZone();
        addCourt();
        addProperties();
        return board;
    }

    /**
     * Adds a congestion zone to a board.
     */
    public void addConZone(){
        Random rand = new Random();
        Integer tempRand = rand.nextInt(spaces - 3) + 1;
        for (int i = 0; i < 3; i++) {
            board.replace(tempRand + i, new ConZone());
        }
    }

    /**
     * Adds a cour to a board.
     */
    public void addCourt(){
        Random rand = new Random();
        Integer tempRand;
        do{
            tempRand = rand.nextInt(spaces - 1) + 1;
        } while (!board.get(tempRand).getType().equals(SpaceType.ROAD));

        board.replace(tempRand, new Court());

    }

    /**
     * Adds properties to a board.
     */
    public void addProperties(){
        Random rand = new Random();

        Integer numOfProperties = Math.round(spaces/4) ;
        if(numOfProperties > propertyNames.size()){
            numOfProperties = propertyNames.size();
        }
        Integer tempRand;

        for (int i = 0; i < numOfProperties; i++) {
            do{
                tempRand = rand.nextInt(spaces - 1) + 1;
            } while (!board.get(tempRand).getType().equals(SpaceType.ROAD));
            String tempName = propertyNames.get(i);
            board.replace(tempRand, new Property(tempName,
                    propertyPrices.get(tempName), propertyRent.get(tempName)));
        }
    }

    /**
     * Creates an instance of and calls the operation for the space.
     *
     * @param currentSpace the space that has been landed on
     *
     * @param currentPlayer the player whose turn it is.
     *
     * @param roll the number rolled by the played.
     *
     * @param type the type of space landed on.
     *
     * @return a message to the user
     */
    public String spaceAction(
            final Integer currentSpace, final Player currentPlayer, final SpaceType type, final Integer roll){
        String message = "";
        switch (type){
            // Amount for landing on/passing home is added during the movement.
            case HOME, ROAD:
            default:
                break;
            case CONZONE:
                ConZone cz = (ConZone) board.get(currentSpace);
                cz.finePlayer(roll, currentPlayer);
                message += "You have landed in a congestion zone, and must pay 10 times your roll";
                break;
            case PROPERTY:
                Property pr = (Property) board.get(currentSpace);
                message += pr.propertyAction(currentPlayer);
                break;
            case COURT:
                Court co = (Court) board.get(currentSpace);
                co.juryDuty(currentPlayer);
                message += "You have landed on court, you must complete jury duty"
                        + "\nYou will be payed £100, but you will miss two turns.";
                break;
        }
        return message;
    }

    /**
     * Adds a property to the HashMap,
     * used in application to create the available properties.
     *
     * @param name the name of the property
     * @param price the cost to buy the property
     * @param rent the cost to pay rent
     */
    public void addProperty(final String name, final Double price, final Double rent){
        propertyNames.add(name);
        propertyPrices.put(name,price);
        propertyRent.put(name,rent);
    }

    /**
     * Gets the list of properties.
     * @return the property names
     */
    public ArrayList<String> getPropertyNames() {
        return propertyNames;
    }

    /**
     * @param index the index of the space that will change
     * @param spaceType the spaceType of the desired new space
     */
    public void editSpace(final Integer index, final SpaceType spaceType) {
        switch (spaceType){
            default:
            case HOME:
                board.put(index,new Home());
                break;
            case COURT:
                board.put(index,new Court());
                break;
            case PROPERTY:
                board.put(index,new Property("ABC", 100.00, 10.00));
                break;
            case CONZONE:
                board.put(index,new ConZone());
                break;
            case ROAD:
                board.put(index,new Road());
                break;
        }
    }
}
