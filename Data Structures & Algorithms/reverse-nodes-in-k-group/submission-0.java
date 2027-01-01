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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode ptr = head, result = null, rp = null;
        int count = 0, arr[] = new int[k];
        while (ptr != null) {
            for (int i=0; (ptr != null) && (i < k); i++) {
                arr[count++] = ptr.val; ptr = ptr.next;
            }
            if (count < k) {
                int start = 0;
                if (null == result) {
                    result = new ListNode(arr[start++]); rp = result;
                }
                for (int i=start; i < count; i++) {
                    rp.next = new ListNode(arr[i]); rp = rp.next;
                }
            } else {
                for (int i=(k-1); i >= 0; i--) {
                    if (null == result) {
                        result = new ListNode(arr[i]); rp = result;
                    } else {
                        rp.next = new ListNode(arr[i]); rp = rp.next;
                    }
                }
            }
            count = 0; Arrays.fill(arr, 0);
        }
        return result;
    }
}
