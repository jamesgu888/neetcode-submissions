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

        StringBuilder res = new StringBuilder();

        while (!heap.isEmpty()) {
            Pair tmp = null;
            if (res.length() > 0 && res.charAt(res.length() - 1) == heap.peek().c) {
                tmp = heap.poll();

                if (heap.size() == 0) {
                    return "";
                }
            }

            Pair cur = heap.poll();
            res.append(cur.c);
            cur.count--;

            if (cur.count > 0) heap.offer(cur);

            if (tmp != null) heap.offer(tmp);
        }

        return res.toString();
    }
}