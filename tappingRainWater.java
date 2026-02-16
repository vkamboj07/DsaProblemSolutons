class Solution {
    public int trap(int[] arr) {
        int n = arr.length;
        int ans = 0;

        // left max array
        int[] left = new int[arr.length];
        left[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            left[i] = Math.max(left[i - 1], arr[i]);
        }

        // right max array
        int[] right = new int[arr.length];
        right[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            right[i] = Math.max(right[i + 1], arr[i]);
        }

        for (int i = 0; i < arr.length; i++) {
            ans += Math.min(left[i], right[i]) - arr[i];
        }

        return ans;
    }
}
