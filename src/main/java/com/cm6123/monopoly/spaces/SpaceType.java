package com.cm6123.monopoly.spaces;

/**
 * Enum that is the types of spaces that appear on the board.
 */
public enum SpaceType {
    /**
     * Road is the basic space that has no actions.
     */
    ROAD,
    /**
     * Home is the same as a road, but it is the starting location
     * and when you pass it you gain £200.
     */
    HOME,
    /**
     * A property can be bought if landed on and when other players
     * land on it after it has been bought, they will pay rent.
     */
    PROPERTY,
    /**
     * A player that lands on the courthouse will miss two turns but gain money.
     */
    COURT,
    /**
     * Players will have to pay tax if they land in the congestion zone.
     */
    CONZONE
}
