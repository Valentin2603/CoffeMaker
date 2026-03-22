package model.action;

import model.Element;

import java.util.ArrayList;
import java.util.List;

public abstract class Action implements Element {
    private List<Element> children;

    protected Action() {
        children = new ArrayList<Element>();
    }

    public void add(Element element) {
        children.add(element);
    }

    public abstract String describe();

    @Override
    public void execute(int level) {
        for (int i = 0; i < level; ++i) {
            System.out.print("  ");
        }
        System.out.println(describe());
        int newLevel = level + 1;
        for (Element element : children) {
            element.execute(newLevel);
        }
    }
}
