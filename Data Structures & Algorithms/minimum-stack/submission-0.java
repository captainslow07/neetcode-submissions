class MinStack {

    List<Integer> stack;
    // this maintains a snapshot of the min value at any point in time
    List<Integer> minStack;
    int topPtr;

    public MinStack() {
        stack = new ArrayList<>();
        minStack = new ArrayList<>();
        topPtr=-1;
    }
    
    public void push(int val) {
        stack.add(val);
        topPtr++;

        if (minStack.isEmpty() || val <= minStack.getLast()) {
            minStack.add(val);
        }
    }
    
    public void pop() {
        int removed = stack.removeLast();
        topPtr--;

        if (removed == minStack.getLast()) {
            minStack.removeLast();
        }
    }
    
    public int top() {
        return stack.get(topPtr);
    }
    
    public int getMin() {
        return minStack.getLast();
    }
}
