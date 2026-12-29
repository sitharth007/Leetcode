class Solution {
    public int largestRectangleArea(int[] height) {
        Stack<Integer> st = new Stack<>();

        int max = 0;

        for(int i = 0;i <= height.length;i++){
            int curr = (i==height.length)? 0: height[i];

            while(!st.isEmpty() && height[st.peek()] > curr){
                int h = height[st.pop()];
                int w;

                if(st.isEmpty()) w = i;
                else w = i - st.peek() - 1;

                max = Math.max(max, h * w);
            }
            st.push(i);
        }
        return max;
    }
}