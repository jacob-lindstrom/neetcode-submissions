class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int num : nums) {
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
        }

        List<int[]> arr = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            arr.add(new int[] { entry.getKey(), entry.getValue()});
        }

        arr.sort((a, b) -> b[1] - a[1]);

        int[] result = new int[k];
        for (int i = 0; i < k; i++){
            result[i] = arr.get(i)[0];
        }

        return result;
        
    }
}
