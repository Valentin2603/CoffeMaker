package model.ingredient;

public class Milk extends Ingredient {
    public Milk(double netto) {
        super(netto);
    }

    @Override
    public String describe() {
        return "Молоко";
    }
}
