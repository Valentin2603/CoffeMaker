package model.ingredient;

import model.Element;

public abstract class Ingredient implements Element {
    private double netto;

    protected Ingredient(double netto) {
        this.netto = netto;
    }

    public abstract String describe();

    @Override
    public void execute(int level) {
        for (int i = 0; i < level; ++i) {
            System.out.print("  ");
        }
        System.out.println(describe() + " (" + netto + " грамм)");
    }
}
