/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
class RecentlyViewedStack {
    public static final int CAPACITY = 10;
    private int[] stack;
    private int top;

    public RecentlyViewedStack() {
        stack = new int[CAPACITY];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == CAPACITY - 1;
    }

    public int size() {
        return top + 1;
    }

    public int count() {
        return size();
    }

    public void clear() {
        top = -1;
    }

    
    public void push(int productId) {
        if (isFull()) {
            clear();
        }
        top++;
        stack[top] = productId;
    }

    public void pop() {
        if (isEmpty()) {
            System.out.println("Recently Viewed Stack is Empty");
            return;
        }
        System.out.println("Popped: " + stack[top]);
        top--;
    }

    public void peek() {
        if (isEmpty()) {
            System.out.println("Recently Viewed Stack is Empty");
            return;
        }
        System.out.println("Top recently viewed ID: " + stack[top]);
    }

    public void display(HashTable store) {
        if (isEmpty()) {
            System.out.println("No recently viewed products.");
            return;
        }
        if (store == null) {
            System.out.println("Store lookup is unavailable.");
            return;
        }

        System.out.println("=== Recently Viewed ===");
        int shown = 0;
        for (int i = top; i >= 0; i--) {
            Product p = store.search(stack[i]);
            if (p == null) {
                continue; // deleted, so skip
            }
            System.out.println(p);
            shown++;
        }
        if (shown == 0) {
            System.out.println("No recently viewed products.");
        }
    }
}
