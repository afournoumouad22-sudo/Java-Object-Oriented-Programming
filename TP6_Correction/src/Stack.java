import java.util.ArrayList;
import java.util.List;

public abstract class Stack implements IStack {
    protected final List<Integer> elements = new ArrayList<>();

    @Override
    public void push(int x) {
        elements.add(x);
    }

    @Override
    public abstract int pop();

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public int size() {
        return elements.size();
    }

    @Override
    public void erase() {
        elements.clear();
    }
}
