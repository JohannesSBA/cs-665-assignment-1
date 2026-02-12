package edu.bu.met.cs665.beverage;

public class Americano extends Coffee{
    /**
     * Creates an American drink
     */
    public Americano(){
        super("Americano", 3.00);
    }

    @Override
    public String brew(){
        return "Americano: Grinding beans; Brewing Espresso; Adding hot water.";
    }
}
