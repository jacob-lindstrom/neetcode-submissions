class Solution {
    public int characterReplacement(String s, int k) {
        int result = 0;
        Map<Character, Integer> count = new HashMap<>();
        int left = 0;
        int maxOccurence = 0;

        for(int i = 0; i < s.length(); i++){
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
            maxOccurence = Math.max(maxOccurence, count.get(s.charAt(i)));

            while((i - left + 1) - maxOccurence > k){
                count.put(s.charAt(left), count.get(s.charAt(left)) - 1);
                left++;
            }

            result = Math.max(result, i - left + 1);
        }

        return result;
    }
}
