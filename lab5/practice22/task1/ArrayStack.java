package practice22.task1;

public class ArrayStack {
    private double[] values;
    private int top;

    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть положительным.");
        }
        values = new double[capacity];
        top = -1;
    }

    public void push(double value) {
        if (isFull()) {
            throw new IllegalStateException("Невозможно выполнить PUSH: стек заполнен.");
        }
        top++;
        values[top] = value;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека.");
        }
        double value = values[top];
        top--;
        return value;
    }

    public double peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст.");
        }
        return values[top];
    }

    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == values.length - 1;
    }
}
