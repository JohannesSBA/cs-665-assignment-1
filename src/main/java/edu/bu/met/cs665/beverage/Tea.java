package edu.bu.met.cs665.beverage;

public abstract class Tea extends BaseBeverage{

    /**
     * Creates a tea with given name and base price
     *
     * @param name
     * @param basePrice
     */
    protected Tea(String name, double basePrice){
        super(name, basePrice);
    }
}
