class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum = 0;
        int total = 0;
        int result = 0;
        for (int i = 0; i < gas.length; i++){
            sum = sum + gas[i] - cost[i];
            total = total + gas[i] - cost[i];
            if (total < 0){
                total = 0;
                result = (i + 1) % gas.length;
            }
        }
        if (sum < 0){
            return -1;
        }

        return result;

    }
}
