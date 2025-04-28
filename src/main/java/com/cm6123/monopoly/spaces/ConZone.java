package com.cm6123.monopoly.spaces;

public class ConZone extends Space{

    /**
     * Constructs a congestion zone space.
     */
    public ConZone(){
        setType(SpaceType.CONZONE);
    }

    /**
     * Calculates the price of the fine.
     *
     * @param roll the number that the player rolled.
     *
     * @return the amount of money for thr fine.
     */
    public Double calcFine(final Integer roll){
        return roll * 10.00;
    }
}
