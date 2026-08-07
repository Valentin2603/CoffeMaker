package model.ingredient;

import model.Element;

public abstract class Ingredient implements Element {
    private double netto;

    protected Ingredient(double netto) {
        this.netto = netto;
    }

    protected Ingredient() {
        this.netto = 0;
    }

    public void setNetto(double netto) {
        this.netto = netto;
    }

    public abstract String describe();

}
