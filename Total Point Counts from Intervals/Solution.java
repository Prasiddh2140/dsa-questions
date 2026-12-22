class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n];
        
        // Step 1: Mark the start and end boundaries in the difference array
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            
            diff[l] += count;
            if (r + 1 < n) {
                diff[r + 1] -= count;
            }
        }
        
        // Step 2: Compute the prefix sum to get the final count at each point
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }
        
        return diff;
    }
}
