class MinStack {
    private Stack<Integer> stack;
    private TreeMap<Integer,Integer> map;
    public MinStack() {
        stack = new Stack<>();
        map = new TreeMap<>();
    }
    
    public void push(int val) {
        stack.push(val);
        map.put(val, map.getOrDefault(val,0) + 1);
    }
    
    public void pop() {
        int toPop = stack.pop();
        map.put(toPop, map.get(toPop) - 1);
        if(map.get(toPop) == 0){
            map.remove(toPop);
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return map.firstKey();
    }
}
