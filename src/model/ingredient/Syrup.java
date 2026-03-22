package model.ingredient;

public class Syrup extends Ingredient {
    public Syrup(double netto) {
        super(netto);
    }

    @Override
    public String describe() {
        return "Сироп";
    }


}
