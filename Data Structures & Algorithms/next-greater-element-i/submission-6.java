class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] next = new int[10001];
        int[] stack = new int[nums2.length];
        int top = -1;

        for (int num : nums2) {
            while (top >= 0 && num > stack[top]) {
                next[stack[top--]] = num;
            }

            next[num] = -1;
            stack[++top] = num;
        }

        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = next[nums1[i]];
        }

        return nums1;
    }
}