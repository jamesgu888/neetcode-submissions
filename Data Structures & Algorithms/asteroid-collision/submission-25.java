class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {
            while (!stack.isEmpty() && stack.peek() > 0 && asteroid < 0) {
                int diff = stack.peek() - Math.abs(asteroid);

                if (diff > 0) {
                    asteroid = 0;
                    break;
                } else if (diff < 0) {
                    stack.pop();
                } else {
                    stack.pop();
                    asteroid = 0;
                    break;
                }
            }

            if (asteroid != 0) stack.push(asteroid);
        }

        int[] res = new int[stack.size()];

        for (int i = 0; i < res.length; i++) {
            res[i] = stack.get(i);
        }

        return res;
    }
}