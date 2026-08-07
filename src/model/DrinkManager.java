package model;

import model.action.Action;

import java.util.ArrayList;
import java.util.List;

public class DrinkManager {
    private final List<Drink> drinks;

    public DrinkManager() {
        drinks = new ArrayList<>();
    }

    public int size() {
        return drinks.size();
    }

    public void add(Drink drink) {
        drinks.add(drink);
    }


    public Drink getElementByIndex(int index) {
        return drinks.get(index);
    }

    public void remove(int index) {
        drinks.remove(index);
    }

    public void updateName(int index, String name) {
        drinks.get(index).setName(name);
    }

    public void updateDrinkElements(int index, Element element) {
        drinks.get(index).setRecipeElement(element);
    }

}
