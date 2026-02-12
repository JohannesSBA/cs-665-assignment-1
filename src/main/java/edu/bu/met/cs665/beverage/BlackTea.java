package edu.bu.met.cs665.beverage;

public class BlackTea extends Tea{
    /**
     * Makes Black Tea
     */
    public BlackTea(){
        super("Black Tea", 1.40);
    }

    @Override
    public String brew(){
        return "Black Tea: heating water; Steeping tea bag";
    }
}
