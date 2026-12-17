class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            // Option 1: Extend left subarray by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Option 2: Extend right subarray by replacing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            // Option 3: Bridge left[i-1] and right[i+1] by replacing nums[i]
            if (i > 0 && i + 1 < n) {
                long gap = (long) nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    long d = gap / 2;
                    boolean leftMatch = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d);
                    boolean rightMatch = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d);

                    if (leftMatch && rightMatch) {
                        ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                    } else if (leftMatch) {
                        ans = Math.max(ans, left[i - 1] + 2);
                    } else if (rightMatch) {
                        ans = Math.max(ans, right[i + 1] + 2);
                    }
                }
            }
        }

        return ans;
    }
}