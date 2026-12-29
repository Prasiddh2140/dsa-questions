import java.util.HashMap;
import java.util.Map;

class Solution {
    public int minSubsets(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;

        for (int num : arr) {
            int currentFreq = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, currentFreq);

            if (currentFreq > maxFreq) {
                maxFreq = currentFreq;
            }
        }

        return maxFreq;
    }
}
