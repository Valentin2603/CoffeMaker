package model.ingredient;

public class CoffeeBeans extends Ingredient {
    public CoffeeBeans(double netto) {
        super(netto);
    }

    @Override
    public String describe() {
        return "Кофейные зёрна";
    }

}
