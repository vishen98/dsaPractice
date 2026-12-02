package com.dsaJava.ArrayProjects.LinkedList.CircularSinglyLinkedList;

public class Main {
    public static void main(String[] args) {
       CircularSinglyLinkedList csll = new CircularSinglyLinkedList();
       csll.createCSLL(5);
       csll.insertCSLL(4,0);
       csll.insertCSLL(67,10);
       csll.insertCSLL(89,15);
       csll.insertCSLL(77,2);
       csll.insertCSLL(84,1);
        System.out.println(csll.head.value);
        System.out.println(csll.head.next.value);
        csll.traverseCSLL();
        csll.searchNode(53);
        csll.deleteNode(1);
        csll.traverseCSLL();
        csll.deleteCSLL();
        csll.traverseCSLL();
    }
}
