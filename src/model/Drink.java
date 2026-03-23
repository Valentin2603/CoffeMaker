package model;

import model.action.Action;

import java.util.ArrayList;
import java.util.List;

public class Drink {
    private List<Action> recipeElements;
    private String name;

    public Drink(String name, List<Action> elements) {
        recipeElements = new ArrayList<Action>(elements);
        this.name = name;
    }

    public void add(Action action) {
        recipeElements.add(action);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setElements(List<Action> elements) {
        recipeElements = elements;
    }

    public void prepare() {
        int level = 1;
        for (Element element : recipeElements) {
            element.execute(level);
        }
    }

}
