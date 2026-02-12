package edu.bu.met.cs665.order;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.condiments.CondimentType;

public final class Drink {

    private final Beverage base;
    private final int milkUnits;
    private final int sugarUnits;
    private final double totalPrice;
    private final String description;

    /**
     * Create a Drink from base and condiments
     *
     * @param base       brewed base bev
     * @param milkUnits  number of milk units
     * @param sugarUnits number of sugar units
     */
    public Drink(Beverage base, int milkUnits, int sugarUnits){
        this.base = base;
        this.milkUnits = milkUnits;
        this.sugarUnits = sugarUnits;
        this.description = bewingDescription();
        this.totalPrice = totalPrice();
    }

    private double totalPrice() {
        double condimentCost = milkUnits + CondimentType.Milk.getUnitPrice() + sugarUnits + CondimentType.SUGAR.getUnitPrice();
        return base.getBasePrice() + condimentCost;
    }

    private String bewingDescription(){
        String sb = "";
        sb += base.brew();
        if (milkUnits > 0){
            sb += " Adding " + milkUnits + " unit(s) of milk.";
        }
        if (sugarUnits > 0){
            sb += " Adding " + sugarUnits + " unit(s) of sugar.";
        }
        return sb;
    }

    public Beverage getBase(){
        return base;
    }

    public int getMilkUnits(){
        return milkUnits;
    }

    public double getSugarUnits(){
        return sugarUnits;
    }

    public double getTotalPrice(){
        return totalPrice;
    }

    public String getDescription(){
        return description;
    }

}
