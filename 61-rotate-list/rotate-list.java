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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null)
        {
            return head;
        }
        else if(head.next==null)
        {
            return head;
        }
        int n = 0;
        ListNode temp = head;
        while(temp != null)
        {
            n++;
            temp = temp.next;
        }
        k = k % n;
        while(k>0)
        {
            ListNode last=head;
            ListNode prev=null;
            while(last.next!=null)
            {
                prev=last;
                last=last.next;
            }
            prev.next=null;
            last.next=head;
            head=last;
            k--;
        }
        return head;
    }
}