class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        int sum = 0, ans = 0;
        int carry = 0;

        ListNode result = new ListNode(0);
        ListNode curr = result;

        while (l1 != null && l2 != null) {

            ans = l1.val + l2.val + carry;

            sum = ans % 10;
            carry = ans / 10;

            ListNode nn = new ListNode(sum);
            curr.next = nn;
            curr = curr.next;

            l1 = l1.next;
            l2 = l2.next;
        }

        while (l1 != null) {

            ans = l1.val + carry;
            sum = ans % 10;
            carry = ans / 10;

            ListNode nn = new ListNode(sum);
            curr.next = nn;
            curr = curr.next;

            l1 = l1.next;
        }

        while (l2 != null) {

            ans = l2.val + carry;
            sum = ans % 10;
            carry = ans / 10;

            ListNode nn = new ListNode(sum);
            curr.next = nn;
            curr = curr.next;

            l2 = l2.next;
        }

        if (carry > 0) {
            curr.next = new ListNode(carry);
        }

        return result.next;
    }
}