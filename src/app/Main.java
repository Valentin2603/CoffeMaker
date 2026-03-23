package app;

import model.Drink;
import model.DrinkManager;
import model.Element;
import model.action.Action;
import model.action.Add;
import model.action.Whip;
import model.ingredient.Milk;
import model.ingredient.Syrup;
import model.ingredient.Water;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.start();
    }
}