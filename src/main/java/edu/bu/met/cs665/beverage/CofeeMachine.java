package edu.bu.met.cs665.beverage;

public class CofeeMachine {

    /**
     * Creats a beverage insttance
     *
     * @param type requested bev
     * @return Bev Implmentation
     */

    public static Beverage create(BeverageType type){
        switch(type){
            case ESPRESSO:
                return new Espresso();
            case AMERICANO:
                return new Americano();
            case LATTE:
                return new Latte();
            case BLACK_TEA:
                return new BlackTea();
            case YELLOW_TEA:
                return new YellowTea();
            case GREEN_TEA:
                return new GreenTea();
            default:
                throw new IllegalArgumentException("Unsupported beverage type: " + type);
        }
    }
}
