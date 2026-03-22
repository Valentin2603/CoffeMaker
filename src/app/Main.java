package app;

import model.Drink;
import model.Element;
import model.action.Action;
import model.action.Add;
import model.action.Whip;
import model.ingredient.Milk;
import model.ingredient.Syrup;
import model.ingredient.Water;

public class Main {
    public static void main(String[] args) {
        Drink drink = new Drink("Латте");
        Element water = new Water(200);
        Element milk = new Milk(300);
        Syrup syrup = new Syrup(20);
        Whip whip = new Whip();
        whip.add(milk);
        Add add = new Add();
        add.add(water);

        add.add(whip);
        add.add(syrup);

        drink.add(add);
        drink.prepare();
    }
}