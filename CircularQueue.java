/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
public class CircularQueue<T> {
    
    private T[] data;
    private int front = -1;
    private int rear = -1;


    public CircularQueue(int capacity) {
        data = (T[]) new Object[capacity];
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return (rear + 1) % data.length == front;
    }

    public int capacity() {
        return data.length;
    }

    public int size() {
        if (isEmpty()) return 0;

        return (rear - front + data.length) % data.length + 1;
    }

   
    public void Enqueue(T x) {
        if (isFull()) {
            return;
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % data.length;
        data[rear] = x;
    }

    
    public T Dequeue() {
        if (isEmpty()) return null;

        T x = data[front];
        data[front] = null;

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % data.length;
        }

        return x;
    }

    public T Front() {
        return isEmpty() ? null : data[front];
    }

    
    public T get(int indexFromFront) {
        if (indexFromFront < 0 || indexFromFront >= size()) {
            return null;
        }

        return data[(front + indexFromFront) % data.length];
    }

    public void clear() {
        for (int i = 0; i < data.length; i++) {
            data[i] = null;
        }

        front = -1;
        rear = -1;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        int n = size();

        for (int i = 0; i < n; i++) {
            System.out.println("  " + (i + 1) + ". " + get(i));
        }
    }
    
}
