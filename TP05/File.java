package TP05;

import java.util.ArrayList;

public class File extends Stack {

    ArrayList<Integer> file = new ArrayList<>();

    @Override
    public void push(int element) {
        file.add(element);
    }

    @Override
    public int pop() {

        if (file.isEmpty()) {
            return 0;
        }

        int element = file.get(0);

        file.remove(0);

        return element;
    }

    @Override
    public boolean isEmpty() {
        return file.isEmpty();
    }

    @Override
    public void erase() {
        file.clear();
    }

    @Override
    public int size() {
        return file.size();
    }
}
