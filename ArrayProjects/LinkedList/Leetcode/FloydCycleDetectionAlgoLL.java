package com.dsaJava.ArrayProjects.LinkedList.Leetcode;

public class FloydCycleDetectionAlgoLL {
    static void main() {

    }

    public boolean isCycleLL(ListNode head){
        ListNode fast = head, slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast != null && fast.equals(slow)){
                return true;
            }
        }
        return false;
    }
}
