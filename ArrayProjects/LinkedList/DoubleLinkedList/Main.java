package com.dsaJava.ArrayProjects.LinkedList.DoubleLinkedList;

public class Main {
    public static void main(String[] args){
        DoubleLinkedList dll = new DoubleLinkedList();
        dll.createDLL(1);
//        System.out.println(dll.head.value);
        dll.insertDLL(2,0);
        dll.insertDLL(3,1);
        dll.insertDLL(24,7);
        dll.insertDLL(77,5);
        dll.insertDLL(7,11);
        System.out.println(dll.head.next.next.next.value);
        dll.traverseDLL();
        dll.reverseTraverseDLL();
        dll.searchNode(24);
        System.out.println();
        dll.deleteNodeDLL(5);
        dll.traverseDLL();
        dll.deleteDLL();
        dll.traverseDLL();
    }
}
