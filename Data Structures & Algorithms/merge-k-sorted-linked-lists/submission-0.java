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
    private ListNode[] preprocess(ListNode[] lists) {
        ListNode[] input = null;
        if ((lists != null) && (lists.length > 0)) {
            int count = 0;
            for (ListNode list : lists) {
                if (list != null) { count++; }
            }
            if (count == lists.length) { input = lists; }
            else {
                input = new ListNode[count];
                int i = 0;
                for (ListNode list : lists) {
                    if (list != null) { input[i++] = list; }
                }
            }
        }
        return input;
    }

    private ListNode merge(ListNode[] lists) {
        ListNode result = null, ptr = null;
        Queue<ListNode> pq = new PriorityQueue<>(
            Comparator.comparingInt(node -> node.val)
        );
        for (ListNode list : lists) { pq.offer(list); }
        while (! pq.isEmpty()) {
            ListNode node = pq.poll();
            if (null == result) { result = new ListNode(node.val); ptr = result; }
            else { ptr.next = new ListNode(node.val); ptr = ptr.next; }
            if (node.next != null) { pq.offer(node.next); }
        }
        return result;
    }

    public ListNode mergeKLists(ListNode[] lists) {
        ListNode[] input = preprocess(lists);
        if (null == input) { return null; }
        return merge(input);
    }
}
