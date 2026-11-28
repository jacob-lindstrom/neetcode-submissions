class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int best = 0;

        while (left <= right){
            int curr = (right - left) * Math.min(heights[left], heights[right]);
            best = Math.max(curr, best);
            if (heights[left] < heights[right]){
                left++;
            }
            else{
                right--;
            }
        }

        return best;

    }
}
