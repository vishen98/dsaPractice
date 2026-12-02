package com.dsaJava.StacksAndQueues;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {

    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(32);
        deque.addFirst(5);
        deque.addLast(7);
        System.out.println(deque);

        deque.remove();
        deque.remove(); // removes and retrieve head | throws exp when empty
        System.out.println(deque);

        deque.add(77);
        deque.add(84);
        System.out.println(deque);

        System.out.println(deque.removeFirst());

        deque.poll(); // removes and retrieve head | DOESN'T throws exp when empty
        System.out.println(deque);
    }
}
