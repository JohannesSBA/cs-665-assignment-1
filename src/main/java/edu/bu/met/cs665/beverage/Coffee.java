package edu.bu.met.cs665.beverage;

public abstract class Coffee extends BaseBeverage{

    /**
     * Creates a coffee with given name and base price
     *
     * @param name
     * @param basePrice
     */
    protected Coffee(String name, double basePrice){
        super(name, basePrice);
    }
}
