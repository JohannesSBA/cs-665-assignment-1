package edu.bu.met.cs665.beverage;

public class Latte extends Coffee{
    /**
     * Creates an American drink
     */
    public Latte(){
        super("Latte", 3.00);
    }

    @Override
    public String brew(){
        return "Latte: Grinding beans; Steaming Milk; Brewing Espresso; Adding Milk to Espresso.";
    }
}
