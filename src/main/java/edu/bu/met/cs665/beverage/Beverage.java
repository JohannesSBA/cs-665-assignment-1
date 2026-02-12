package edu.bu.met.cs665.beverage;


public interface Beverage {

    /**
     * Returns the name of the beverage.
     *
     * @return beverage name
     */
    String getName();

    /**
     * Returns the base price of the beverage.
     *
     * @return base price
     */
    double getBasePrice();

    /**
     * @return brewing description
     */
    String brew();
}
