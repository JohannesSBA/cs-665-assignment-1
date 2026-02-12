package edu.bu.met.cs665.beverage;

/**
 * Base implementation for beverages that stores common properties
 * such as name and base price.
 */
public abstract class BaseBeverage implements Beverage {

    private final String name;
    private final double basePrice;

    /**
     * Creates a new beverage with the given name and base price.
     *
     * @param name      beverage display name
     * @param basePrice base price of the beverage
     */
    protected BaseBeverage(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getBasePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return name;
    }
}
