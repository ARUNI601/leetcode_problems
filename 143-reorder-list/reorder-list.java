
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
        slow.next = null;
        ListNode temp = head;
        while(mid != null && temp != null)
        {
            ListNode last = mid;
            while(last.next != null && last.next.next != null)
            {
                last = last.next;
            }
            ListNode lastNode = last.next;
            if(lastNode == null)
            {
                lastNode = mid;
                mid = null;
            }
            else
            {
                last.next = null;
            }
            ListNode curr = temp.next;
            temp.next = lastNode;
            lastNode.next = curr;
            temp = curr;
        }
    }
}
