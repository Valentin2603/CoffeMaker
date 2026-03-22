package model.ingredient;

public class Water extends Ingredient {
    public Water(double netto) {
        super(netto);
    }

    @Override
    public String describe() {
        return "Вода";
    }
}
