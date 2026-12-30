public class Pile extends Stack {

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Structure vide");
        }
        return elements.remove(elements.size() - 1);
    }
}
