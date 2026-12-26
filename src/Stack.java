/**
 * Stack.java
 *
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        16.11.2026
 */

public class Stack {

    private char[] items;
    private int top;

    public Stack(int capacity) {
        items = new char[capacity];
        top = -1;
    }

    public void push(char value) {
        if (isFull()) {
            System.out.println("Stack overflow: cannot push '" + value + "'.");
            return;
        }
        top++;
        items[top] = value;
    }

    public char pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow: stack is empty.");
            return '\0';
        }
        char value = items[top];
        top--;
        return value;
    }

    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == items.length - 1;
    }
}
