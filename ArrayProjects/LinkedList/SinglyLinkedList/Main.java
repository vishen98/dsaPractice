package com.dsaJava.ArrayProjects.LinkedList.SinglyLinkedList;

public class Main {
    public static void main(String[] args){
        SinglyLinkedList sLL = new SinglyLinkedList();
        sLL.createSinglyLinkedList(5);
//        System.out.println(sLL.head.value);
        sLL.insertInLinkedList(6, 1);
        sLL.insertInLinkedList(7, 13);
        sLL.insertInLinkedList(8, 14);
        sLL.insertInLinkedList(9, 15);
        sLL.insertInLinkedList(10, 0);
        sLL.traverseSinglyLinkedList();
//        System.out.println(sLL.head.next.next.value);
//        sLL.searchNode(13);
//        sLL.deletionOfNode(6);
        sLL.deleteSLL();
        sLL.traverseSinglyLinkedList();
    }
}
