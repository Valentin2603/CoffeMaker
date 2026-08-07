package model.ingredient;

public class Ice extends Ingredient {
    public Ice(double netto) {
        super(netto);
    }

    @Override
    public String describe() {
        return "Лёд";
    }
}
