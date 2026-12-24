class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = Arrays.stream(piles).max().getAsInt();
        int result = hi;

        while(lo <= hi) {
            int mid = (lo + hi) / 2;

            int count = 0;
            for (int n : piles){
                count += Math.ceil((double) n / mid);
            }

            if (count <= h) {
                result = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return result;


    }
}
