/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package implementingpseudo;

/**
 *
 * @author Acer
 */
public class ImplementingPseudo {
    private int[] arr;     // underlying array
    private int size;      // number of elements in the list
    private int capacity;  // max capacity of array

    // constructor
    public ImplementingPseudo(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    // Add element at the end
    public void add(int value) {
        if (size == capacity) {
            System.out.println("List is full! Cannot add " + value);
            return;
        }
        arr[size++] = value;
    }

    // Poll (remove and return the first element)
    public int poll() {
        if (size == 0) {
            System.out.println("List is empty! Cannot poll.");
            return -1;
        }
        int first = arr[0];
        // shift all elements left
        for (int i = 1; i < size; i++) {
            arr[i - 1] = arr[i];
        }
        size--;
        return first;
    }

    // Peek (view first element without removing)
    public int peek() {
        if (size == 0) {
            System.out.println("List is empty! Nothing to peek.");
            return -1;
        }
        return arr[0];
    }

    // Pop (remove and return last element)
    public int pop() {
        if (size == 0) {
            System.out.println("List is empty! Cannot pop.");
            return -1;
        }
        return arr[--size];
    }

    // Utility method to print the list
    public void printList() {
        System.out.print("List: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Main method for testing
    public static void main(String[] args) {
        ImplementingPseudo list = new ImplementingPseudo(10);

        list.add(10);
        list.add(20);
        list.add(30);
        list.printList(); // 10 20 30

        System.out.println("Peek: " + list.peek()); // 10

        System.out.println("Poll: " + list.poll()); // 10
        list.printList(); // 20 30

        System.out.println("Pop: " + list.pop()); // 30
        list.printList(); // 20

        list.add(40);
        list.add(50);
        list.printList(); // 20 40 50
    }
}

