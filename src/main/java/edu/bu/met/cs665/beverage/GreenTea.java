package edu.bu.met.cs665.beverage;

public class GreenTea extends Tea{
    /**
     * Makes Green Tea
     */
    public GreenTea(){
        super("Green Tea", 1.40);
    }

    @Override
    public String brew(){
        return "Green Tea: heating water; Steeping tea bag";
    }
}
