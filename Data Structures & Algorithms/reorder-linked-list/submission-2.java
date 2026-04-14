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
        ListNode slow=head;
        ListNode fast=head;

 
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        ListNode list2 = slow.next;
        slow.next = null;
        list2 = reverseList(list2);
        
        
       
        ListNode first = head;
        while(list2!=null){
            ListNode tmp1 = first.next;
            ListNode tmp2 = list2.next;
            
            first.next = list2;
            list2.next = tmp1;


            first = tmp1;
            list2=tmp2;
        }
        

    }

    private ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;

        ListNode curr = reverseList(head.next);

        head.next.next = head;
        head.next=null;
        return curr;

    } 
}
