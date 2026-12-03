class Solution {
    class Pair {
        char c;
        int count;
        int cd;

        Pair(char c, int count, int cd) {
            this.c = c;
            this.count = count;
            this.cd = cd;
        }
    }

    public int leastInterval(char[] tasks, int n) {
        Map<Character, Pair> map = new HashMap<>();

        for (char c : tasks) {
            map.putIfAbsent(c, new Pair(c, 0, 0));
            map.get(c).count++;
        }

        PriorityQueue<Pair> heap = new PriorityQueue<>((a, b) -> Integer.compare(b.count, a.count));
        Queue<Pair> queue = new LinkedList<>();
        int turn = 0;

        for (Pair pair : map.values()) {
            heap.offer(pair);
        }

        while (!heap.isEmpty() || !queue.isEmpty()) {
            if (!heap.isEmpty()) {
                Pair cur = heap.poll();
                cur.count--;
                cur.cd = turn + n;

                if (cur.count > 0) {
                    queue.offer(cur);
                }
            }

            if (!queue.isEmpty() && queue.peek().cd == turn) {
                heap.offer(queue.poll());
            }

            turn++;
        }

        return turn;
    }
}
