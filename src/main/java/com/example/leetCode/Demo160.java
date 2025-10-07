package com.example.leetCode;

/**
 *
 * <a href="https://leetcode.cn/problems/intersection-of-two-linked-lists/description/?envType=problem-list-v2&envId=t79LTxQN">相交链表</a>
 */
public class Demo160 {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        ListNode a = headA;
        ListNode b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;

        }
        return a;
    }

    public class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

}

