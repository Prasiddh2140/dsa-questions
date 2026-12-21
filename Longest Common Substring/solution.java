class solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if (n == 0 || m == 0) {
            return 0;
        }

        // Keep s2 as the shorter string to minimize array size
        if (m > n) {
            return longCommSubstr(s2, s1);
        }

        int[] prev = new int[m + 1];
        int maxLen = 0;

        for (int i = 1; i <= n; i++) {
            char c1 = s1.charAt(i - 1);
            // Traverse right-to-left so prev[j - 1] still holds the previous row's value
            for (int j = m; j >= 1; j--) {
                if (c1 == s2.charAt(j - 1)) {
                    prev[j] = prev[j - 1] + 1;
                    if (prev[j] > maxLen) {
                        maxLen = prev[j];
                    }
                } else {
                    prev[j] = 0;
                }
            }
        }

        return maxLen;
    }
}

