class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {
            int curAsteroid = asteroids[i];

            if (stack.isEmpty()) {
                stack.push(curAsteroid);
                continue;
            }

            int prevAsteroid = stack.peek();

            while (!stack.isEmpty() && prevAsteroid > 0 && curAsteroid < 0) {
                prevAsteroid = stack.pop();

                if (prevAsteroid > Math.abs(curAsteroid)) {
                    curAsteroid = prevAsteroid;
                    break;
                } else if (prevAsteroid < Math.abs(curAsteroid)) {
                    if (stack.isEmpty()) {
                        break;
                    }

                    prevAsteroid = stack.peek();
                } else {
                    curAsteroid = 0;
                    break;
                }
            }
            
            if (curAsteroid != 0) stack.push(curAsteroid);
        }

        int[] res = new int[stack.size()];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }

        return res;
    }
}