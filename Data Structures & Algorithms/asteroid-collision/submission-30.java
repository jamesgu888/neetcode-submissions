class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {
            while (!stack.isEmpty() && stack.peek() > 0 && asteroid < 0) {
                int prevAsteroid = stack.peek();

                if (Math.abs(asteroid) > prevAsteroid) {
                    stack.pop();
                } else if (Math.abs(asteroid) < prevAsteroid) {
                    asteroid = 0;
                } else {
                    stack.pop();
                    asteroid = 0;
                }
            }

            if (asteroid != 0) {
                stack.push(asteroid);
            }
        }

        int[] res = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            res[i] = stack.get(i);
        }
        
        return res;
    }
}