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
    private int countNodes(ListNode p) {
        int count = 0;
        while (p != null) { count++; p = p.next; }
        return count;
    }

    private ListNode splitList(ListNode head, int count) {
        int half = ((count / 2) + (count % 2));
        for (int i=(count % 2); i < half; i++) { head = head.next; }
        ListNode revlist = head.next; head.next = null;
        ListNode preprev = null, prev = revlist, next = revlist.next;
        while (next != null) {
            revlist = next; next = revlist.next;
            revlist.next = prev; prev.next = preprev;
            preprev = prev; prev = revlist;
        }
        return revlist;
    }

    private void printList(ListNode p) {
        while (p != null) {
            System.out.print(p.val + " | "); p = p.next;
        }
        System.out.println();
        return;
    }

    public void reorderList(ListNode head) {
        int count = countNodes(head);
        if (count > 2) {
            ListNode revlist = splitList(head, count);
            // printList(head);
            // printList(revlist);
            ListNode prev = head, next = head.next, revnext = revlist.next;
            while ((next != null) && (revlist != null)) {
                prev.next = revlist; revlist.next = next;
                prev = next; revlist = revnext; next = next.next;
                revnext = ((revlist != null) ? revlist.next : null);
            }
        }
        return;
    }
}
