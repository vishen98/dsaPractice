package com.dsaJava.ArrayProjects.LinkedList.CircularDoubleLinkedList;

public class Main {
    public static void main (String[] args){
        CircularDoublyLinkedList cdll = new CircularDoublyLinkedList();
        cdll.createCDLL(1);
        cdll.insertNode(2,0);
        cdll.insertNode(3,1);
        cdll.insertNode(4,2);
        cdll.insertNode(5,3);
        cdll.insertNode(6,4);
//        System.out.println(cdll.head.next.value);
//        cdll.deleteNode(5);
        cdll.deleteCDLL();
        cdll.traverseCDLL();
        cdll.reverseTraversalCDLL();
        cdll.searchNode(1);
    }
}
