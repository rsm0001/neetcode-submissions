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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int sz = 0;
        ListNode ptr = head;
        while (ptr != null) { sz++; ptr = ptr.next; }
        ptr = head;
        if (sz == n) {
            head = head.next; ptr.next = null;
        } else {
            for (int i=1; i < (sz - n); i++) { ptr = ptr.next; }
            ListNode temp = ptr.next; ptr.next = temp.next; temp.next = null;
        }
        return head;
    }
}
