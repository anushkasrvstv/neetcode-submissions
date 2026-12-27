class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer>stack=new Stack<>();
        int n=heights.length;int maxArea=0;
        for(int i=0;i<=n;i++){
            int current=(i==n) ?0 : heights[i];
            while(!stack.isEmpty() && current < heights[stack.peek()]){
                int height=heights[stack.pop()];
                int width;
                if(stack.isEmpty()){
                    width=i;
                }
                else{
                    width=i-stack.peek()-1;
                }
                int area=width*height;
                maxArea=Math.max(maxArea,area);
            }
            stack.push(i);
        }
        return maxArea;
    }
}
