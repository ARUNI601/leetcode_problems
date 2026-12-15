
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null)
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
        if(k == 0)
        {
            return head;
        }
        temp=head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = head;
        temp = head;
        for(int i = 1; i < n-k; i++)
        {
            temp = temp.next;
        }
        head = temp.next;
        temp.next = null;
        return head;
    }
}
