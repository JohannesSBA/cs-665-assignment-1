package edu.bu.met.cs665.beverage;

public class YellowTea extends Tea{
    /**
     * Makes YellowTea
     */
    public YellowTea(){
        super("Yellow Tea", 1.60);
    }

    @Override
    public String brew(){
        return "Yellow Tea: heating water; Steeping tea bag";
    }
}
