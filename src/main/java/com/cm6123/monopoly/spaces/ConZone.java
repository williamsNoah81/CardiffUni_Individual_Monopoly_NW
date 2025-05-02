package com.cm6123.monopoly.spaces;

import com.cm6123.monopoly.game.Player;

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
     * @param player the player who landed in the zone.
     */
    public void finePlayer(final Integer roll, final Player player) {
        player.removeFunds(roll * 10.00);
    }
}
