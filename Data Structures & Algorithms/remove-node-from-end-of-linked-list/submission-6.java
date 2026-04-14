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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // if(head.next==null) return null;
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode fast = dummy;
        for(int i=0;i<n;i++){
            fast = fast.next;
        }

        // ListNode slow =new ListNode();
        // slow.next = head;
        ListNode slow =dummy;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }

        slow.next = slow.next.next;
        return dummy.next;
    }
}
