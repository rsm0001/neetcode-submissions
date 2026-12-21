class LRUCache {
    private class Node {
        public int key = -1, val = -1;
        public Node prev = null, next = null;
    }

    private final Node head, tail;
    private final int maxCount;
    private Map<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        head = new Node(); tail = new Node();
        head.next = tail; tail.prev = head;
        maxCount = capacity;
    }

    private void moveToFront(Node node) {
        Node next = head.next;
        head.next = node; node.prev = head;
        node.next = next; next.prev = node;
        return;
    }

    private void removeNode(Node node) {
        Node prev = node.prev, next = node.next;
        node.prev = node.next = null;
        prev.next = next; next.prev = prev;
        return;
    }
    
    public int get(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            removeNode(node);
            moveToFront(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        Node node = null;
        if (map.containsKey(key)) {
            node = map.get(key);
            node.val = value;
            removeNode(node);
        } else {
            if (maxCount == map.size()) {
                Node last = tail.prev, prev = tail.prev.prev;
                prev.next = tail; tail.prev = prev;
                last.prev = null; last.next = null;
                map.remove(last.key);
            }
            node = new Node(); node.key = key; node.val = value;
            map.put(key, node);
        }
        moveToFront(node);
        return;
    }
}
