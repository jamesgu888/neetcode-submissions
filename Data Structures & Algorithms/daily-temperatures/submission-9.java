class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];

            while (!stack.isEmpty() && temp > temperatures[stack.peek()]) {
                res[stack.peek()] = i - stack.pop();
            }

            stack.push(i);
        }

        return res;
    }
}
