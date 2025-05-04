package com.cm6123.monopoly.spaces;

import com.cm6123.monopoly.game.Player;

public class Property extends Space{
    /**
     * The name of the property.
     */
    private final String propertyName;

    /**
     * The price of the property.
     */
    private final Double propertyPrice;

    /**
     * The rent price of the property.
     */
    private final Double propertyRent;

    /**
     * The owner of the property.
     */
    private Player owner;

    /**
     * If the property has an owner.
     */
    private Boolean hasOwner;

    /**
     * Constructs a property.
     * @param name the property name
     * @param price the price of the property
     * @param rent the rent cost when landing on this property
     */
    public Property(final String name, final Double price, final Double rent){
        this.propertyName = name;
        this.propertyPrice = price;
        this.propertyRent = rent;
        this.hasOwner = false;
        setType(SpaceType.PROPERTY);
    }

    /**
     * Lets the player buy the property.
     *
     * @param newOwner the player who is buying the property
     */
    public void buyProperty(final Player newOwner) {
        this.owner = newOwner;
        this.hasOwner = true;
        newOwner.removeFunds(propertyPrice);
        newOwner.addPropertyOwnership(this);
    }

    /**
     * Lets a player pay the owner of the property.
     *
     * @param renter the player who is paying rent
     *
     * @return a message to the user
     */
    public String rentProperty(final Player renter) {
        String message = renter.removeFunds(propertyRent);
        owner.addFunds(propertyRent);
        return message;
    }

    /**
     * Chooses the action for the property.
     *
     * @param player the player who landed on the property
     *
     * @return a message to the user
     */
    public String propertyAction(final Player player) {
        String message = "";
        if (hasOwner){
            message += rentProperty(player);
        } else {
            buyProperty(player);
        }
        return message;
    }

    /**
     * gets the name of the property.
     * @return the property name
     */
    public String getName() {
        return propertyName;
    }

    /**
     * gets the ownership status of the property.
     * @return whether the property is owned
     */
    public Boolean getHasOwner(){
        return hasOwner;
    }

    /**
     * gets the price of the property.
     * @return the property price
     */
    public Double getPrice(){
        return propertyPrice;
    }

    /**
     * gets the rent price of the property.
     * @return the property rent price
     */
    public Double getRent(){
        return propertyRent;
    }

    /**
     * gets the property owner.
     * @return the player that owns this property
     */
    public Player getOwner(){
        return owner;
    }

    /**
     * Used to remove the owner of the property, used in bankruptcy.
     */
    public void removeOwner() {
        owner = null;
        hasOwner = false;
    }
}
