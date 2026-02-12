package edu.bu.met.cs665;

import edu.bu.met.cs665.machine.VendingMachine;
import org.junit.Before;
import org.junit.Test;

import edu.bu.met.cs665.beverage.BeverageType;
import edu.bu.met.cs665.order.DrinkOrder;
import edu.bu.met.cs665.order.Drink;

import static org.junit.Assert.*;

/**
 * Write some Unit tests for your program like the examples below.
 */

public class VendingMachineTest {

    private VendingMachine machine = new VendingMachine();


    @Test
    public void testBewingEspressoNoCondiments() {
        DrinkOrder order = new DrinkOrder(BeverageType.ESPRESSO, 0, 0);
        Drink drink = machine.brew(order);

        assertEquals("Espresso", drink.getBase().getName());
        assertEquals(0, drink.getMilkUnits());
        assertEquals(0, drink.getSugarUnits(), 0.001);
        assertEquals(3.00, drink.getTotalPrice(), 0.001);
    }

    @Test
    public void testBewingLatteWCondiments() {
        DrinkOrder order = new DrinkOrder(BeverageType.LATTE, 2, 1);
        Drink drink = machine.brew(order);

        assertEquals("Latte", drink.getBase().getName());
        assertEquals(2, drink.getMilkUnits());
        assertEquals(1, drink.getSugarUnits(), 0.001);
        assertEquals(7.00, drink.getTotalPrice(), 0.001);
    }

    @Test
    public void testCondimentLimit(){
        assertThrows(IllegalArgumentException.class, () ->
                new DrinkOrder(BeverageType.ESPRESSO,4,0 ));
    }

    @Test
    public void testBrewDescriptionContainsCondiments(){
        DrinkOrder order = new DrinkOrder(BeverageType.BLACK_TEA, 1, 3);

        Drink drink = machine.brew(order);
        String desc = drink.getDescription();

        assertTrue(desc.contains("Black Tea"));
        assertTrue(desc.contains("milk"));
        assertTrue(desc.contains("sugar"));

    }
}
