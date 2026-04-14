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
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second = slow.next;
        
        slow.next = null;
        second = reverseList(second);
        

        ListNode first = head;
        while(first!=null && second!=null ){
            ListNode f1 = first;
            first = first.next;
            ListNode s1 = second;
            second = second.next;
            f1.next=s1;
            s1.next=first; 
        }
        


    }

    private ListNode reverseList(ListNode head){
        if(head==null||head.next==null) return head;
        ListNode current = reverseList(head.next);

        head.next.next = head;
        head.next=null;
        return current; 
    }
}
