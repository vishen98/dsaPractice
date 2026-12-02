package com.dsaJava.StacksAndQueues.CustomQueues;

public class QueueMain {

    public static void main(String[] args) throws Exception {
        CustomQueue queue = new CustomQueue(5);
        queue.insert(3);
        queue.insert(6);
        queue.insert(5);
        queue.insert(2);
        queue.insert(4);
        queue.insert(7);

        queue.display();

        System.out.println(queue.remove());
        queue.display();

        CustomCircularQueue cQueue = new CustomCircularQueue(5);
        cQueue.insert(3);
        cQueue.insert(6);
        cQueue.insert(5);
        cQueue.insert(9);
        cQueue.insert(4);
//
        cQueue.display();

        System.out.println(cQueue.remove());
        cQueue.insert(7);
        cQueue.display();

    }
}
