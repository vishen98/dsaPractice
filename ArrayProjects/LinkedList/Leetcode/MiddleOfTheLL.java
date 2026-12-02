package com.dsaJava.ArrayProjects.LinkedList.Leetcode;

public class MiddleOfTheLL {

    static void main() {

    }

    public ListNode middleNode(ListNode head) {
            if (head == null) return head;

            ListNode slow = head;
            ListNode fast = head;

            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }

            return slow;
    }

}
