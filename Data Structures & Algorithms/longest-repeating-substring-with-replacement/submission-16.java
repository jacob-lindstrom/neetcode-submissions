class Solution {
    public int characterReplacement(String s, int k) {
        int result = 0;
        Map<Character, Integer> occurences = new HashMap<>();
        
        int maxFreq = 0;
        int left = 0;
        for(int i = 0; i < s.length(); i++){
            occurences.put(s.charAt(i), occurences.getOrDefault(s.charAt(i), 0) + 1);
            maxFreq = Math.max(maxFreq, occurences.get(s.charAt(i)));

            while ((i - left + 1) - maxFreq > k){
                occurences.put(s.charAt(left), occurences.get(s.charAt(left)) - 1);
                left++;
            }

            result = Math.max(result, i - left + 1);

        }

        return result;
    }
}
