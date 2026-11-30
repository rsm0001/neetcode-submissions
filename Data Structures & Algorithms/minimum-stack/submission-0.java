class MinStack {
    private final Queue<Integer> pq = new PriorityQueue<>();
    private final Set<Integer> set = new HashSet<>();
    private final Stack<Integer> stack = new Stack<>();

    public MinStack() {}
    
    public void push(int val) {
        stack.push(val); pq.offer(val);
        return;
    }
    
    public void pop() {
        set.add(stack.pop());
        while (set.contains(pq.peek())) {
            int elt = pq.peek();
            pq.poll(); set.remove(elt);
        }
        return;
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return pq.peek();
    }
}
