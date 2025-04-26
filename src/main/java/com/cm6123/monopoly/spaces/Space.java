package com.cm6123.monopoly.spaces;

public class Space {
    /**
     * The space type of this space.
     */
    private final SpaceType type;

    /**
     * Default constructor creates a road type space.
     */
    public Space(){
        type = SpaceType.ROAD;
    }

    /**
     * Constructs a new space.
     * @param thisSpace the type of space being created
     */
    public Space(final SpaceType thisSpace){
        type = thisSpace;
    }

    /**
     * Gets the type of the space.
     * @return the spaceType
     */
    public SpaceType getType() {
        return type;
    }
}
