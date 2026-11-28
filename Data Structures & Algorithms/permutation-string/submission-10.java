class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int size = s1.length() - 1;
        
        // sort s1
        char[] chars = s1.toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);

        int left = 0;
        int right = 0 + size;

        while(right < s2.length()){
            char[] letters = s2.substring(left, right + 1).toCharArray();
            Arrays.sort(letters);
            String curr = new String(letters);

            if(sorted.equals(curr)) return true;
            left++;
            right++;

        }
        return false;
    }
}
