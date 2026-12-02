package com.dsaJava.ArrayProjects.LinkedList.InteviewQuestion;

public class Main {
    public static void main(String[] args){
        LinkedList ll = new LinkedList();
        ll.createLL(1);
        ll.insertNode(2);
        ll.insertNode(3);
        ll.insertNode(4);
        ll.insertNode(2);
        ll.insertNode(4);
        ll.insertNode(5);
        ll.traversalLL();
        Questions ques = new Questions();
//        ques.deleteDups(ll);
//        Node nd = ques.nthToLast(ll,6);
        LinkedList llt = ques.partition(ll, 4);
        ll.traversalLL();
//        System.out.println(nd.value);
    }
}
