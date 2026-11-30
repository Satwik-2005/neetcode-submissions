class Pair {
    int value;
    int index;

    public Pair(int value, int index) {
        this.value = value;
        this.index = index;
    }
}

class StockSpanner {

    static Stack<Pair> stack;
    int ind = -1;
    int ans = 0;
    
    public StockSpanner() {
        stack = new Stack<>();
    }
    
    public int next(int price) {
        ind += 1;

        while(!stack.isEmpty()  &&  stack.peek().value <= price)
            stack.pop();

        ans = ind - (stack.isEmpty() ? -1 : stack.peek().index);
        stack.push(new Pair(price, ind));

        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */