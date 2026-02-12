package edu.bu.met.cs665.condiments;

public enum CondimentType {
    Milk(0.50),
    SUGAR(0.50);

    private final double unitPrice;

    CondimentType(double unitPrice){
        this.unitPrice = unitPrice;
    }

    /**
     * Return the price per unit
     *
     * @return unit price
     */
    public double getUnitPrice(){
        return unitPrice;
    }
}
