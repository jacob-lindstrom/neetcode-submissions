class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int size = s1.length();
        int left = 0;
        int right = size;

        //sort s1
        char[] sorted = s1.toCharArray();
        Arrays.sort(sorted);
        String s = new String(sorted);

        while(right - 1 < s2.length()){
            char[] curr = s2.substring(left, right).toCharArray();
            Arrays.sort(curr);
            String currSorted = new String(curr);

            if(s.equals(currSorted)) return true;
            left++;
            right++;

        }

        return false;
    }
}
