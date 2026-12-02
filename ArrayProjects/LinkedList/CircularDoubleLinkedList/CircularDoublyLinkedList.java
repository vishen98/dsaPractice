package com.dsaJava.ArrayProjects.LinkedList.CircularDoubleLinkedList;

public class CircularDoublyLinkedList {
    public DoublyNode head;
    public DoublyNode tail;
    public int size;

    //Create CDLL

    DoublyNode createCDLL(int nodeValue) {
        head = new DoublyNode();
        DoublyNode newNode = new DoublyNode();
        newNode.value = nodeValue;
        head = newNode;
        tail = newNode;
        newNode.next =newNode;
        newNode.prev =newNode;
        size = 1;
        return head;
    }

    //Insertion method
    void insertNode (int nodeValue, int location){
        DoublyNode newNode = new DoublyNode();
        newNode.value = nodeValue;
        if (head == null){
            createCDLL(nodeValue);
            return;
        } else if (location == 0){
            newNode.next = head;
            newNode.prev = tail;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        } else if(location >= size){
            newNode.next = head;
            newNode.prev =tail;
            tail.next =newNode;
            head.prev = newNode;
            tail = newNode;
        } else {
            DoublyNode tempNode = head;
            int index = 0;
            while (index < location -1){
                tempNode = tempNode.next;
                index++;
            }
            newNode.prev = tempNode;
            newNode.next = tempNode.next;
            tempNode.next = newNode;
            newNode.next.prev = newNode;
        }
        size++;
    }
    //Traverse CDLL
    void traverseCDLL (){
        if (head !=null){
            DoublyNode tempNode = head;
            for(int i = 0; i<size; i++){
                System.out.print(tempNode.value);
                if(i != size -1){
                    System.out.print(" -> ");
                }
                tempNode = tempNode.next;
            }
        }else{
            System.out.println("The CDLL does not exist");
        }
        System.out.println();
    }

    //Reverse traverseal
    void reverseTraversalCDLL(){
        if (head != null){
            DoublyNode tempNode = tail;
            for(int i = 0; i <size; i++){
                System.out.print(tempNode.value);
                if(i != size-1){
                    System.out.print(" <- ");
                }
                tempNode = tempNode.prev;
            }
            System.out.println();

        }else{
            System.out.println("The CDLL does not exist!");
        }
    }

    // Searching for node in CDLL
    boolean searchNode (int nodeValue){
        if (head != null){
            DoublyNode tempNode = head;
            for(int i=0; i<size; i++){
                if(tempNode.value == nodeValue){
                    System.out.println("The node found at the location: "+i);
                    return  true;
                }
                tempNode = tempNode.next;
            }
        }
        System.out.println("Node not found");
        return false;
    }

    //Deletion of a node from CDLL
    public void deleteNode(int location) {
        if (head == null) {
            System.out.println("The CDLL does not exist!");
            return;
        } else if (location == 0) {
            if (size == 1) {
                head.prev = null;
                head.next = null;
                head = null;
                tail = null;
            } else {
                head = head.next;
                head.prev = tail;
                tail.next = head;

            }
            size--;
            return;
        } else if (location >= size) {
            if (size == 1) {
                head.prev = null;
                head.next = null;
                head = null;
                tail = null;
            } else {
                tail = tail.prev;
                head.prev = tail;
                tail.next= head;
            }
            size--;
            return;
        } else{
            DoublyNode tempNode = head;
            for(int i = 0; i <location -1; i++){
                tempNode = tempNode.next;
            }
            tempNode.next = tempNode.next.next;
            tempNode.next.prev = tempNode;
            size--;
        }
    }

    //Delete entire CDLL
    public void deleteCDLL(){
        DoublyNode tempNode = head;
        for(int i = 0; i<size; i++){
            tempNode.prev = null;
            tempNode = tempNode.next;
        }
        head = tail = null;
        System.out.println("The CDLL has been deleted!");
    }

}
