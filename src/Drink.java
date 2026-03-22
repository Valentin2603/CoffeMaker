import java.util.ArrayList;
import java.util.List;

public class Drink {
    private List<Element> drinkElements;

    public Drink() {
        drinkElements = new ArrayList<>();
    }

    public List<Element> getDrinkElements() {
        return drinkElements;
    }

    public void setDrinkElements(List<Element> drinkElements) {
        this.drinkElements = drinkElements;
    }

    public void addElement(Element element) {
        drinkElements.add(element);
    }

    public void prepare() {
        for (Element element : drinkElements) {
            element.execute();
        }
    }

}
