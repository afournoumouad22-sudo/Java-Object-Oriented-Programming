package TP05;

abstract class Stack implements Istack {

    public abstract void push(int element);

    public abstract int pop();

    public abstract boolean isEmpty();

    public abstract void erase();

    public abstract int size();
}
