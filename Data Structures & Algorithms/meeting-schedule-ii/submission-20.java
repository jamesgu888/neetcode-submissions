/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Interval> heap = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a.end, b.end);
        });

        int res = 0;

        for (Interval interval : intervals) {
            while (!heap.isEmpty() && heap.peek().end <= interval.start) {
                heap.poll();
            }

            heap.offer(interval);
            res = Math.max(res, heap.size());
        }

        return res;
    }
}
