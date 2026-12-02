/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = slow.next;
        slow.next = null;

        ListNode prev = null;
        ListNode curr = second;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode dummy = new ListNode(0);
        ListNode p1 = head;
        ListNode p2 = prev;
        
        while(p1 != null && p2 != null){
            ListNode next = p1;
            dummy.next = next;
            p1 = p1.next;
            dummy = dummy.next;
            next = p2;
            dummy.next = next;
            p2 = p2.next;
            dummy = dummy.next;
        }

        if(p1 != null){
            dummy.next = p1;
        }else{
            dummy.next = p2;
        }
        
    }
}
