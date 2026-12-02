package com.dsaJava.ArrayProjects.LinkedList;

public class Practice {
    public static void main(String[] args) {
        //Singly LL
        NodeS nodeS1 = new NodeS();
        NodeS nodeS2 = new NodeS();
        nodeS1.value = 1;
        nodeS1.next = nodeS2;
        nodeS2.value = 2;
        nodeS2.next = null;

        //Doubly LL

        NodeD nodeD1 = new NodeD();
        NodeD nodeD2 = new NodeD();

        nodeD1.value = 1;
        nodeD1.prev = null;
        nodeD1.next = nodeD2;
        nodeD2.next = null;
        nodeD2.value = 2;
        nodeD2.prev = nodeD1;
    }
}

class NodeS{

    public int value;
    public NodeS next;
}


class NodeD{

    public int value;
    public NodeD next;
    public NodeD prev;
}
