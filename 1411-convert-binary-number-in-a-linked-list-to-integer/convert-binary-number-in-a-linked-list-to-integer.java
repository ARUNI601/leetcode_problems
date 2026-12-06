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
    public static ListNode reverse(ListNode head)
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
    public int getDecimalValue(ListNode head) {
        int sum=0;
        int sq=1;  
        head=reverse(head);
        ListNode temppp=head;
        if(temppp==null)
        {
            return 0;
        }
        else if (temppp.val==1)
        {
            sum+=1;
        }
        ListNode temp1=head.next;
        while(temp1!=null)
        {
            int f=1;
            if(temp1.val==1)
            {
                for(int i=1;i<=sq;i++)
                {
                    f*=2;
                }
                sum+=f;
            }
            sq++;
            temp1=temp1.next;
        }
        return sum;
    }
}