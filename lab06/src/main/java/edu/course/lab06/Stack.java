package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public final class Stack<T> {
    private final List<T> elements = new ArrayList<>();

    public void push(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Null не допускается");
        }
        elements.add(value);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return elements.removeLast();
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return elements.getLast();
    }

    public int size() {
        return elements.size();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }
}