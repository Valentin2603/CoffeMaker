package model;

import model.action.Action;

public class Drink {
    private Element recipeElement;
    private String name;

    public Drink(String name, Element element) {
        recipeElement = element;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setRecipeElement(Element userRecipeElement) {
        recipeElement = userRecipeElement;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void prepare() {
        int level = 1;
        if (recipeElement instanceof Action action) {
            action.execute(level);
        } else {
            System.out.println(recipeElement.describe());
        }
    }

}
