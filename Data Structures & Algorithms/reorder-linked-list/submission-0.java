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
        //Find half
        //Create 2 Lists
        //Reverse the 2nd half
        //Merge both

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

        ListNode p1 = head;
        ListNode p2 = prev;
        
        while(p1 != null && p2 != null){
            ListNode next = p1.next;
            p1.next = p2;
            p1 = next;
            next = p2.next;
            p2.next = p1;
            p2 = next;
        }



    }
}
