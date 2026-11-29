class Solution {
    public int findMin(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;
        int result = nums[0];

        while (lo <= hi){
            if (nums[lo] < nums[hi]){
                result = Math.min(nums[lo], result);
                break;
            }
            int mid = lo + ((hi - lo) / 2);
            result = Math.min(result, nums[mid]);
            if (nums[mid] >= nums[lo]){
                lo = mid + 1;
            }
            else{
                hi = mid - 1;
            }

        }

        return result;
    }
}
