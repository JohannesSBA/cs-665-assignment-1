/**
 * Name: FIRST_NAME LAST_NAME
 * Course: CS-665 Software Designs & Patterns
 * Date: MM/DD/YYYY
 * File Name: Main.java
 * Description: Write a description for this class
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.beverage.BeverageType;
import edu.bu.met.cs665.machine.VendingMachine;
import edu.bu.met.cs665.order.DrinkOrder;
import edu.bu.met.cs665.order.Drink;
import org.apache.logging.log4j.core.config.Order;

/**
 * This is the Main class.
 */
public class Main {

  /**
   * A main method to run examples.
   * You may use this method for development purposes as you start building your
   * assignments/final project.  This could prove convenient to test as you are developing.
   * However, please note that every assignment/final projects requires JUnit tests.
   */
  public static void main(String[] args) {
    VendingMachine machine = new VendingMachine();

    DrinkOrder order = new DrinkOrder(BeverageType.LATTE, 2, 1);
    Drink drink = machine.brew(order);

    System.out.println("Prepared drink: " + drink.getBase().getName());
    System.out.println("Milk units: " + drink.getMilkUnits());
    System.out.println("Sugar units: " + drink.getSugarUnits());
    System.out.println("Total price: " + drink.getTotalPrice());
    System.out.println("Steps: " + drink.getDescription());
  }



}
