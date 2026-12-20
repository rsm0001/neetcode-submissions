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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode l3 = null, ptr = null;
        int carry = 0;
        while ((l1 != null) || (l2 != null)) {
            int val1 = 0, val2 = 0;
            if (l1 != null) { val1 = l1.val; l1 = l1.next; }
            if (l2 != null) { val2 = l2.val; l2 = l2.next; }
            int val3 = (carry + val1 + val2);
            carry = 0;
            if (val3 > 9) { carry = 1; val3 -= 10; }
            if (null == ptr) { ptr = new ListNode(val3); l3 = ptr; }
            else { ptr.next = new ListNode(val3); ptr = ptr.next; }
        }
        if (1 == carry) { ptr.next = new ListNode(1); }
        return l3;
    }
}
