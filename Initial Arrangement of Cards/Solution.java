import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bit[i] += 1;
            int parent = i + (i & -i);
            if (parent <= n) {
                bit[parent] += bit[i];
            }
        }

        int maxStep = Integer.highestOneBit(n);
        int[] res = new int[n];
        int rem = n;
        int cur = 0;

        for (int k = 1; k <= n; k++) {
            cur = (cur + k) % rem;
            int target = cur + 1;

            int pos = 0;
            for (int step = maxStep; step > 0; step >>= 1) {
                int next = pos + step;
                if (next <= n && bit[next] < target) {
                    target -= bit[next];
                    pos = next;
                }
            }
            pos++;

            res[pos - 1] = k;

            for (int idx = pos; idx <= n; idx += idx & -idx) {
                bit[idx] -= 1;
            }
            rem--;
        }

        ArrayList<Integer> ans = new ArrayList<>(n);
        for (int val : res) {
            ans.add(val);
        }
        return ans;
    }
}
