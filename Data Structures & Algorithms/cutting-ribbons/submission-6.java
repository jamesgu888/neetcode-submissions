class Solution {
    public int maxLength(int[] ribbons, int k) {
        int l = 1;
        int r = Integer.MIN_VALUE;
        int sum = 0;
        for (int ribbon : ribbons) {
            r = Math.max(r, ribbon);
            sum += ribbon;
        }

        if (sum < k) return 0;

        while (l < r) {
            int mid = l + (r - l + 1) / 2;

            if (numRibbons(ribbons, mid) >= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        return l;
    }

    public int numRibbons(int[] ribbons, int n) {
        int res = 0;

        for (int ribbon : ribbons) {
            while (ribbon >= n) {
                ribbon -= n;
                res++;
            }
        }

        return res;
    }
}
