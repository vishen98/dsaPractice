package com.dsaJava.ArrayProjects.LinkedList.DoubleLinkedList;

public class DoubleLinkedList {
    DoublyNode head;
    DoublyNode tail;
    int size;

    public DoublyNode createDLL(int nodeValue){
        head = new DoublyNode();
        DoublyNode newNode = new DoublyNode();
        newNode.value = nodeValue;
        newNode.next = null;
        newNode.prev = null;
        head = newNode;
        tail = newNode;
        size = 1;
        return head;
    }

    // Insertion Method
    public void insertDLL(int nodeValue, int location){
        DoublyNode newNode = new DoublyNode();
        newNode.value = nodeValue;
        if (head == null){
            createDLL(nodeValue);
            return;
        } else if(location ==0){
            newNode.next = head;
            newNode.prev = null;
            head.prev = newNode;
            head = newNode;
        }else if(location >=size){
            newNode.next =null;
            tail.next = newNode;
            newNode.prev  = tail;
            tail = newNode;
        }else {
            DoublyNode tempNode = head;
            int index = 0;
            while (index < location-1) {
                tempNode = tempNode.next;
                index++;
            }
            newNode.prev=tempNode;
            newNode.next = tempNode.next;
            tempNode.next = newNode;
            newNode.next.prev = newNode;
        }
        size++;
    }

    //Traverse DLL
    public void traverseDLL() {
        if (head != null){
            DoublyNode tempNode = head;
            System.out.println("\n");
            for (int i = 0;i<size;i++){
                System.out.print(tempNode.value);
                if (i != size-1){
                    System.out.print(" -> ");
                }
                tempNode = tempNode.next;

            }
        }else {
            System.out.println("The Dll does not exist!");
        }
        System.out.println("\n");
    }

    //Reverse Traversal DLL
    public void reverseTraverseDLL(){
        if (head != null){
            DoublyNode tempNode = tail;
            for (int i = 0; i < size; i++){
                System.out.print(tempNode.value);
                if(i != size-1) {
                    System.out.print(" <- ");
                }
                tempNode = tempNode.prev;
            }
        }else {
            System.out.println("The DLL does not exist!");
        }
        System.out.println("\n");
    }

    // Searching method DLL
    public boolean searchNode(int nodeValue) {
        if (head != null){
            DoublyNode tempNode = head;
            for(int i = 0; i < size; i++){
                if (tempNode.value == nodeValue){
                    System.out.print("The node is found at location " + i);
                    return true;
                }
                tempNode = tempNode.next;
            }
        }
        System.out.println("Node not found!");
        return false;
    }

    // Deletion Method
    public void deleteNodeDLL(int location){
        if (head == null){  // logic when DLL is empty
            System.out.println("The DLL does not exist");
            return;
        } else if (location ==0) {  //logic when need to delete from begining
            if (size == 1){     // when size is 1
                head = null;
                tail = null;
                size--;
                return;
            } else {    // when size is more than 1
                head = head.next;
                head.prev = null;
                size--;
            }
        } else if (location >= size-1){ // logic to delete last element
            DoublyNode tempNode = tail.prev;
            if (size == 1) {
                head = null;
                tail = null;
                size--;
                return;
            } else {
                tempNode.next = null;
                tail = tempNode;
                size--;
            }
        } else {    // logic to delete element from any location
            System.out.println(size);
            DoublyNode tempNode = head;
            for (int i = 0; i < location-1; i++) {
                tempNode = tempNode.next;
            }
                 tempNode.next = tempNode.next.next;
                tempNode.next.prev = tempNode;

            size--;
        }
    }

    //Delete entire DLL

    public void deleteDLL() {
        DoublyNode tempNode = head;
        for (int i = 0; i< size; i++){
            tempNode.prev = null;
            tempNode = tempNode.next;
        }
        head = null;
        tail = null;
        System.out.println("The DLL has been deleted!");
    }
}
