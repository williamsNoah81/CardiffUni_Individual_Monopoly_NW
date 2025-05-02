package com.cm6123.monopoly.spaces;

import com.cm6123.monopoly.game.Player;

public class Court extends Space{

    /**
     * Constructs a Court space.
     */
    public Court(){
        setType(SpaceType.COURT);
    }

    /**
     * Calculates the price of the fine.
     *
     * @param player the player who landed in the zone.
     */
    public void juryDuty(final Player player) {
        player.addMissingTurns(2);
        player.addFunds(100.00);
    }
}
