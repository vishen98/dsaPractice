package com.dsaJava.StacksAndQueues;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueuesExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(3);
        queue.add(6);
        queue.add(5);
        queue.add(32);
        queue.add(3);
        queue.add(98);
        queue.add(9);
        queue.add(23);
        System.out.println(queue.remove()); // remove first and give as output: 3
        System.out.println(queue.remove()); // remove first and give as output: 6
        System.out.println(queue.remove()); // remove first and give as output: 5
        System.out.println(queue.remove()); // remove first and give as output: 32
        System.out.println(queue.remove()); // remove first and give as output: 3
        System.out.println(queue.remove()); // remove first and give as output: 98
        System.out.println(queue.remove()); // remove first and give as output: 9
        System.out.println(queue.remove()); // remove first and give as output: 23
       // System.out.println(queue.remove()); // Exception in thread "main" java.util.NoSuchElementException
        System.out.println(queue.peek()); // Just check who' s at the first: 6 : null when nothing is there
    }
}
