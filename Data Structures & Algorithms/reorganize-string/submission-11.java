class Solution {
    class Pair {
        char c;
        int count;

        Pair(char c, int count) {
            this.c = c;
            this.count = count;
        }
    }

    public String reorganizeString(String s) {
        Map<Character, Pair> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.putIfAbsent(c, new Pair(c, 0));
            map.get(c).count++;
        }

        PriorityQueue<Pair> heap = new PriorityQueue<>((a, b) -> Integer.compare(b.count, a.count));

        for (Pair pair : map.values()) {
            heap.offer(pair);
        }

        Stack<Pair> stack = new Stack<>();
        String res = "";

        while (!heap.isEmpty()) {
            while (res.length() > 0 && res.charAt(res.length() - 1) == heap.peek().c) {
                stack.push(heap.poll());

                if (heap.size() == 0) {
                    return "";
                }
            }

            Pair cur = heap.poll();
            res += cur.c;
            cur.count--;

            if (cur.count > 0) heap.offer(cur);

            while (!stack.isEmpty()) {
                heap.offer(stack.pop());
            }
        }

        return res;
    }
}