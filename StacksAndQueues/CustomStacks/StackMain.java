package com.dsaJava.StacksAndQueues.CustomStacks;

public class StackMain {
    public static void main(String[] args) throws CustomStackException {
//        CustomStack stack = new CustomStack(5);
        CustomStack stack = new CustomDynamicStack(5);
        stack.push(86);
        stack.push(32);
        stack.push(12);
        stack.push(4);
        stack.push(5);
        stack.push(5);
        stack.push(5);

//        stack.push(5);// Stack is Full
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
//        System.out.println(stack.pop());// throws exception stack empty

        System.out.println(stack.peek());


    }
}
