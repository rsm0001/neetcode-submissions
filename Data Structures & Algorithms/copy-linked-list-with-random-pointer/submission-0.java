/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    private Node copyNode(Node ptr) {
        Node ptr1 = null;
        if (ptr != null) {
            ptr1 = new Node(ptr.val);
        }
        return ptr1;
    }

    public Node copyRandomList(Node head) {
        Map<Node, Node> map = new HashMap<>();
        Node ptr = head, copyHead = null, ptr1 = null;
        while (ptr != null) {
            if (null == ptr1) { copyHead = copyNode(ptr); ptr1 = copyHead; }
            else { ptr1.next = copyNode(ptr); ptr1 = ptr1.next; }
            map.put(ptr, ptr1);
            ptr = ptr.next;
        }
        ptr = head;
        while (ptr != null) {
            ptr1 = map.get(ptr);
            ptr1.random = map.get(ptr.random);
            ptr = ptr.next;
        }
        return copyHead;
    }
}
