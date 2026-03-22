package model;

import java.util.ArrayList;
import java.util.List;

public class Drink {
    private List<Element> recipeElements;
    private String name;

    public Drink(String name) {
        recipeElements = new ArrayList<>();
        this.name = name;
    }

    public void add(Element element) {
        recipeElements.add(element);
    }

    public void prepare() {
        for (Element element : recipeElements) {
            element.execute();
        }
    }

}
