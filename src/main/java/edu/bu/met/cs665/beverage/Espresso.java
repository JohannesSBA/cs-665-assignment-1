package edu.bu.met.cs665.beverage;

public class Espresso extends Coffee{

    /**
     * Creates a standard Espresso
     */
    public Espresso(){
        super("Espresso",2.00);
    }

    @Override
    public String brew() {
        return "Espresso: Grinding beans; Hot water passing through the grounds; "
                + "Dispensing shot.";
    }
}
