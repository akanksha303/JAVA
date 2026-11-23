package Recursion;

import java.util.Stack;

public class Reversestack {
    // Brute Force
    public static Stack<Integer> reverse(Stack<Integer> s) {
        Stack<Integer> map = new Stack<>();
        while (!s.isEmpty()) {
            map.push(s.pop());
        }
        return map;
    }

    // Helper for recursion
    public static void bottom(Stack<Integer> map, int element) {
        if (map.isEmpty()) {
            map.push(element);
            return;
        }

        int temp = map.pop();
        bottom(map, element);
        map.push(temp);
    }

    // Using recursion
    public static void reverses(Stack<Integer> map) {
        if (map.isEmpty()) {
            return;
        }

        int top = map.pop();
        reverses(map);
        bottom(map, top);
    }

    public static void main(String[] args) {
        Stack<Integer> s1 = new Stack<>();
        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println("Original Stack 1: " + s1);
        s1 = reverse(s1);
        System.out.println("Brute Force Reversed: " + s1); // Output: [30, 20, 10]

        System.out.println("---------------------------");

        Stack<Integer> s2 = new Stack<>();
        s2.push(1);
        s2.push(2);
        s2.push(3);

        System.out.println("Original Stack 2: " + s2);
        reverses(s2);
        System.out.println("Recursion Reversed: " + s2);   // Output: [3, 2, 1]
    }
}

