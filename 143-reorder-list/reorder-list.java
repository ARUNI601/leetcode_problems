
class Solution {
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next != null && fast.next.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow.next;
        slow.next=null;
        ListNode temp=null;
        ListNode curr=mid;
        ListNode prev=null;
        while(curr!=null)
        {
            temp=curr.next;
            curr.next=prev;
            prev=curr;
            curr=temp;
        }
        ListNode head1=prev;
        temp=head;
        while(head1!=null)
        {
            curr=temp.next;
            temp.next=head1;
            ListNode ne=head1.next;
            head1.next=curr;
            head1=ne;
            temp=curr;
        }
    }
}
