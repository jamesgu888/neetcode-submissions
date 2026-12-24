class Solution {
    public int[] getOrder(int[][] tasks) {
        int[][] arr = new int[tasks.length][3];
        
        for (int i = 0; i < tasks.length; i++) {
            arr[i][0] = tasks[i][0];
            arr[i][1] = tasks[i][1];
            arr[i][2] = i;
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            return (a[1] == b[1]) ? Integer.compare(a[2], b[2]) : Integer.compare(a[1], b[1]);
        });

        int[] res = new int[tasks.length];
        int arrIdx = 0;
        int time = arr[0][0];

        for (int i = 0; i < res.length; i++) {
            if (heap.isEmpty()) {
                time = Math.max(time, arr[arrIdx][0]);
            }

            while (arrIdx < arr.length && arr[arrIdx][0] <= time) {
                heap.offer(arr[arrIdx]);
                arrIdx++;
            }

            int[] cur = heap.poll();
            res[i] = cur[2];
            time += cur[1];
        }

        return res;
    }
}

/*

1 4 : 0 , 2 1 : 2, 3 3 : 1

*/