package TP05;

import java.util.ArrayList;

public class Pile extends Stack {

    ArrayList<Integer> pile = new ArrayList<>();

    @Override
    public void push(int element) {
        pile.add(element);
    }

    @Override
    public int pop() {

        if (pile.isEmpty()) {
            return 0;
        }

        int element = pile.get(pile.size() - 1);

        pile.remove(pile.size() - 1);

        return element;
    }

    @Override
    public boolean isEmpty() {
        return pile.isEmpty();
    }

    @Override
    public void erase() {
        pile.clear();
    }

    @Override
    public int size() {
        return pile.size();
    }
}