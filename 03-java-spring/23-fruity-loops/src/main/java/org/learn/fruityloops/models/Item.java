package org.learn.fruityloops.models;

/**
 * @file Item.java
 * @description Models a single fruit with a name and a price.
 */
public class Item {

    // = MEMBER VARIABLES === //
    private String name;
    private double price;

    // = CONSTRUCTORS ======= //

    /**
     * Creates an item with the given name and price.
     *
     * @param name  the name of the fruit
     * @param price the price of the fruit in dollars
     */
    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // = GETTERS & SETTERS == //

    /** @return the price in dollars */
    public double getPrice() {
        return price;
    }

    /** @param price the new price in dollars */
    public void setPrice(double price) {
        this.price = price;
    }

    /** @return the name of the fruit */
    public String getName() {
        return name;
    }

    /** @param name the new name of the fruit */
    public void setName(String name) {
        this.name = name;
    }
}
