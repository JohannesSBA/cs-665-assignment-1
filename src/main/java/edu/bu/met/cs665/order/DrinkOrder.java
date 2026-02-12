package edu.bu.met.cs665.order;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.beverage.BeverageType;

public class DrinkOrder {

    public static final int MAX_UNITS_PER_CONDIMENT = 3;

    private final BeverageType beverageType;
    private final int milkUnits;
    private final int sugarUnits;

    public DrinkOrder(BeverageType beverageType, int milkUnits, int sugarUnits) {
        validateCondimentUnits(milkUnits, sugarUnits);
        this.beverageType = beverageType;
        this.milkUnits = milkUnits;
        this.sugarUnits = sugarUnits;
    }

    private void validateCondimentUnits(int milkUnits, int sugarUnits) {
        if (milkUnits < 0 || sugarUnits < 0) {
            throw new IllegalArgumentException("Condiment units cannot be negative.");
        }
        if (milkUnits > MAX_UNITS_PER_CONDIMENT || sugarUnits > MAX_UNITS_PER_CONDIMENT) {
            throw new IllegalArgumentException(
                    "Cannot add more than " + MAX_UNITS_PER_CONDIMENT
                            + " units of milk or sugar.");
        }
    }

    public BeverageType getBeverageType() {
        return beverageType;
    }

    public int getMilkUnits() {
        return milkUnits;
    }

    public int getSugarUnits() {
        return sugarUnits;
    }
}
