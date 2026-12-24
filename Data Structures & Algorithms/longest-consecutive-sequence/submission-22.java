class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        int result = 1;
        Set<Integer> set = new HashSet<>();

        for(int n : nums){
            set.add(n);
            int i = 1;
            int count = 1;

            while(set.contains(n - i)){
                count++;
                i++;
            }

            i = 1;
            while(set.contains(n + i)){
                count++;
                i++;
            }

            result = Math.max(result, count);
        }

        return result;

    }
}
