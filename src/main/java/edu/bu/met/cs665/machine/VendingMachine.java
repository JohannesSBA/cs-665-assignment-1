package edu.bu.met.cs665.machine;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.beverage.CofeeMachine;
import edu.bu.met.cs665.order.DrinkOrder;
import edu.bu.met.cs665.order.Drink;

public class VendingMachine {

    /**
     * Brews a drink according to order
     *
     * @param order drink order from the user
     */
    public Drink brew(DrinkOrder order){
        Beverage bev = CofeeMachine.create(order.getBeverageType());
        return new Drink(bev, order.getMilkUnits(), order.getSugarUnits());
    }
}
