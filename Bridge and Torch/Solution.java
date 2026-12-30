import java.util.Arrays;

class Solution {
    public int minTime(int[] times) {
        int n = times.length;
        if (n == 0) return 0;
        if (n == 1) return times[0];

        Arrays.sort(times);
        int totalTime = 0;
        int i = n - 1;

        // Process the two slowest people at a time while at least 4 people remain
        while (i >= 3) {
            int option1 = 2 * times[0] + times[i - 1] + times[i];
            int option2 = times[0] + 2 * times[1] + times[i];

            totalTime += Math.min(option1, option2);
            i -= 2;
        }

        // Handle the remaining 2 or 3 people
        if (i == 2) {
            // 3 people left: t0, t1, t2
            totalTime += times[0] + times[1] + times[2];
        } else if (i == 1) {
            // 2 people left: t0, t1
            totalTime += times[1];
        }

        return totalTime;
    }
}
