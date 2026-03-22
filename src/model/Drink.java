package model;

import java.util.ArrayList;
import java.util.List;

public class Drink {
    private List<Element> recipeElements;
    private String name;

    public Drink(String name) {
        recipeElements = new ArrayList<Element>();
        this.name = name;
    }

    public void add(Element element) {
        recipeElements.add(element);
    }

    public void prepare() {
        int level = 1;
        System.out.println("Готовим " + name);
        for (Element element : recipeElements) {
            element.execute(level);
        }
    }

}
