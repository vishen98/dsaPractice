package com.dsaJava.StacksAndQueues;

import java.util.Stack;

public class StacksExample {



    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(86);
        stack.push(32);
        stack.push(12);
        stack.push(4);
        stack.push(5);
        stack.push(67);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
//        System.out.println(stack.pop());
    }
}
