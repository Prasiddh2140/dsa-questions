import java.util.*;

class solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        // Store {value, original_index}
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Sort by value to get elements in their final sorted order
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        // direction: -1 means positions are decreasing (front insertions),
        //             1 means positions are increasing (back insertions)
        int direction = -1; 

        for (int i = 1; i < n; i++) {
            int prevPos = pairs[i - 1][1];
            int currPos = pairs[i][1];

            if (direction == -1) {
                if (currPos > prevPos) {
                    // Switched from front insertions to back insertions
                    direction = 1;
                }
            } else {
                if (currPos < prevPos) {
                    // Cannot insert at front after back insertions began;
                    // start a new deque
                    deques++;
                    direction = -1;
                }
            }
        }

        return deques;
    }
}
