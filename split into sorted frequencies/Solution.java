import java.util.*;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int num : arr) {
            int idx = upperBound(tails, num);

            if (idx == tails.size()) {
                // No subsequence ends with an element > num, start a new one
                tails.add(num);
            } else {
                // Append num to the subsequence with the smallest ending > num
                tails.set(idx, num);
            }
        }

        return tails.size();
    }

    // Finds the first index in list where list.get(index) > target
    private int upperBound(ArrayList<Integer> list, int target) {
        int low = 0, high = list.size();
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (list.get(mid) <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
