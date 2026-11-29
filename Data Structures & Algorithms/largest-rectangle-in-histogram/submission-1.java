class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        
        Stack<Integer> stack = new Stack<>();
        int maxArea = Integer.MIN_VALUE;
        int nse = 0;
        int pse = 0;

        for(int i=0;i<n;i++) {
            while(!stack.isEmpty()  &&  heights[stack.peek()] > heights[i]) {
                int element = stack.pop();
                nse = i;
                pse = stack.isEmpty() ? -1 : stack.peek();

                maxArea = Math.max(maxArea, heights[element] * (nse - pse - 1));
            }

            stack.push(i);
        }

        while(!stack.isEmpty()) {
            int element = stack.pop();
            nse = n;
            pse = stack.isEmpty() ? -1 : stack.peek();

            maxArea = Math.max(maxArea, heights[element] * (nse - pse - 1));
        }

        return maxArea;
    }
}
