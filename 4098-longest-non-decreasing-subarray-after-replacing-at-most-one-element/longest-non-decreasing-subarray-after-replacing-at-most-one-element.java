class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        // Longest non-decreasing subarray ending at i
        pref[0] = 1;
        int maxLen = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
            maxLen = Math.max(maxLen, pref[i]);
        }

        // Longest non-decreasing subarray starting at i
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        // Try replacing element at index i
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pref[i - 1] : 0;
            int right = (i < n - 1) ? suff[i + 1] : 0;

            // Option 1 & 2: Extend only left or only right
            maxLen = Math.max(maxLen, Math.max(left, right) + 1);

            // Option 3: Bridge left and right if valid
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left + 1 + right);
            }
        }

        return maxLen;
    }
}