public class File extends Stack {

    @Override
    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Structure vide");
        }
        return elements.remove(0);
    }
}
