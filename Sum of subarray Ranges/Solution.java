import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        long totalSum = sumSubarrayMax(arr) - sumSubarrayMin(arr);
        return (int) totalSum;
    }

    private long sumSubarrayMax(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                int right = i - mid;
                sum += (long) arr[mid] * left * right;
            }
            stack.push(i);
        }
        return sum;
    }

    private long sumSubarrayMin(int[] arr) {
        int n = arr.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                int right = i - mid;
                sum += (long) arr[mid] * left * right;
            }
            stack.push(i);
        }
        return sum;
    }
}
