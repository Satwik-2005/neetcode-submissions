class FreqStack {
    private Map<Integer, Integer> freq;
    private Map<Integer, Stack<Integer>> group;
    private int maxFreq;

    public FreqStack() {
        freq = new HashMap<>();
        group = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;
        freq.put(val, f);

        if(f > maxFreq)
            maxFreq = f;

        group.computeIfAbsent(f, k -> new Stack<>()).push(val);
    }

    public int pop() {
        Stack<Integer> top = group.get(maxFreq);
        int val = top.pop();

        freq.put(val, freq.get(val) - 1);

        if(top.isEmpty())
            maxFreq--;

        return val;
    }
}