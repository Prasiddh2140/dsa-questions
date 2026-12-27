class solution {
    public int[] bitonicArray(int n, int l, int r) {
        // Maximum possible length of a valid bitonic sequence in [l, r]
        long maxLen = 2L * (r - l) + 1;
        if (n > maxLen) {
            return new int[]{-1};
        }

        int[] res = new int[n];

        // Decreasing part (including peak r) can have at most (r - l + 1) elements,
        // and we must leave at least 1 element for the increasing part before r.
        int decLen = (int) Math.min((long) n - 1, (long) r - l + 1);
        int incLen = n - decLen;

        int idx = 0;

        // 1. Strictly increasing prefix up to r - 1
        int start = r - incLen;
        for (int i = 0; i < incLen; i++) {
            res[idx++] = start + i;
        }

        // 2. Strictly decreasing suffix starting from peak r
        for (int i = 0; i < decLen; i++) {
            res[idx++] = r - i;
        }

        return res;
    }
}
