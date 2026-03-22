package model.action;

import model.Element;

import java.util.ArrayList;
import java.util.List;

public abstract class Action implements Element {
    private List<Element> children;

    protected Action() {
        children = new ArrayList<>();
    }

    public void add(Element element) {
        children.add(element);
    }

    public abstract String describe();

    @Override
    public void execute() {
        System.out.println(describe());
        for (Element element : children) {
            element.execute();
        }
    }
}
