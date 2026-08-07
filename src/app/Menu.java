package app;

import model.Drink;
import model.DrinkManager;
import model.Element;
import model.action.*;
import model.ingredient.*;

import java.util.*;

public class Menu {
    private final DrinkManager drinkManager;
    private static Scanner sc;

    public Menu() {
        drinkManager = new DrinkManager();
        sc = new Scanner(System.in);
    }

    public static int readChoice(int min, int max) {
        while (true) {
            String raw = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(raw);
            } catch (Exception e) {
                System.out.println("Неправильный ввод! Введите число от " + min + " до " + max + ".\n");
                continue;
            }

            if (choice > max || choice < min) {
                System.out.println("Неправильный ввод! Введите число от " + min + " до " + max + ".\n");
                continue;
            }
            return choice;
        }
    }

    private boolean isEmpty() {
        if (drinkManager.size() == 0) {
            System.out.println("Список напитков пуст");
            return true;
        }
        return false;
    }

    private void see() {
        boolean flag = isEmpty();
        if (flag) return;

        System.out.println("Напитки:\n");
        for (int i = 1; i <= drinkManager.size(); ++i) {
            Drink drink = drinkManager.getElementByIndex(i-1);
            System.out.println(i + ". " + drink.getName());
        }
    }

    private void prepare() {
        boolean flag = isEmpty();
        if (flag) return;
        System.out.println("Напитки:\n");
        for (int i = 1; i <= drinkManager.size(); ++i) {
            Drink drink = drinkManager.getElementByIndex(i-1);
            System.out.println(i + ". " + drink.getName());
            drink.prepare();
            System.out.println();
            System.out.println();
        }
    }

    private int chooseElement() {
        System.out.println("Выберите элемент:");
        System.out.println("""
                1. Добавить
                2. Перемешать
                3. Вскипятить
                4. Пролить
                5. Перемолоть
                6. Взбить
                7. Вода
                8. Молоко
                9. Кофейное зерно
                10. Сироп
                11. Лёд""");

        return readChoice(1, 11);
    }

    private int AskForNetto() {
        System.out.println("Введите массу продукта:");
        int netto = sc.nextInt();
        sc.nextLine();
        return netto;
    }

    private Element buildElement(int choice) {

        switch (choice) {
            case 1 -> {
                return new Add();
            }
            case 2 -> {
                return new Mix();
            }
            case 3 -> {
                return new Boil();
            }
            case 4 -> {
                return new Pour();
            }
            case 5 -> {
                return new Grind();
            }
            case 6 -> {
                return new Whip();
            }
            case 7 -> {
                int netto = AskForNetto();
                return new Water(netto);
            }
            case 8 -> {
                int netto = AskForNetto();
                return new Milk(netto);
            }
            case 9 -> {
                int netto = AskForNetto();
                return new CoffeeBeans(netto);
            }
            case 10 -> {
                int netto = AskForNetto();
                return new Syrup(netto);
            }
            case 11 -> {
                int netto = AskForNetto();
                return new Ice(netto);
            }
            default -> System.out.println("Неправильный ввод");
        }

        return null;
    }


    private Element createElementRecursive() {
        int choiceElement = chooseElement();
        Element rootElement = buildElement(choiceElement);
        while (true) {
            if (rootElement instanceof Action action) {
                System.out.println("Уровень вложенности - " + rootElement.describe() + "\n");
                System.out.println("1) добавить элемент\n" +
                        "2) выйти из вложенности");

                int choice = readChoice(1, 2);
                if (choice == 2) {
                    return rootElement;
                }

                Element element = createElementRecursive();
                action.add(element);

            } else if (rootElement instanceof Ingredient ingredient) {
                return ingredient;
            }
        }

    }

    private void create() {
        System.out.print("Введите название: ");
        String name = sc.nextLine();
        Element recipe = createElementRecursive();

        Drink drink = new Drink(name, recipe);
        drinkManager.add(drink);

    }

    private void remove() {
        boolean flag = isEmpty();
        if (flag) return;
        see();
        int choice = readChoice(1, drinkManager.size());
        drinkManager.remove(choice-1);
    }

    private void updateName(int choice) {
        System.out.print("Введите новое название: ");
        String name = sc.nextLine();
        drinkManager.updateName(choice-1, name);
    }

    private void updateRecipe(int choice) {
        drinkManager.updateDrinkElements(choice-1, createElementRecursive());
    }

    private void update() {
        boolean flag = isEmpty();
        if (flag) return;
        System.out.println("Выберите напиток для изменения:");
        see();

        int choice = readChoice(1, drinkManager.size());
        System.out.println("1. Изменить название\n" +
                "2. Изменить рецепт");
        int choiceTypeUpdate = readChoice(1,2);
        switch (choiceTypeUpdate) {
            case 1 -> updateName(choice);
            case 2 -> updateRecipe(choice);
        }
    }

    public void start() {
        while (true) {
            System.out.println("Выберите действие:");
            System.out.println("1. Создать");
            System.out.println("2. Просмотреть");
            System.out.println("3. Обновить");
            System.out.println("4. Удалить");
            System.out.println("5. Выйти");

            int choice = readChoice(1,5);

            switch (choice) {
                case 1 -> create();
                case 2 -> prepare();
                case 3 -> update();
                case 4 -> remove();
                case 5 -> {
                    return;
                }
            }
        }
    }
}
