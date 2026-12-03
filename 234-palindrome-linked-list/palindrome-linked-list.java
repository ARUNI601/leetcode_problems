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
    public ListNode reverse(ListNode head)
        {
            ListNode curr=head;
            ListNode prev=null;
            ListNode temp=null;
            while(curr!=null)
            {
                temp=curr.next;
                curr.next=prev;
                prev=curr;
                curr=temp;
            }
            return prev;
        }
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode newhead=reverse(slow.next);
        ListNode temp=head;
        while(temp!=null && newhead!=null)
        {
            if(temp.val!=newhead.val)
            {
                return false;
            }
            temp=temp.next;
            newhead=newhead.next;
        }
        return true;
    }

}