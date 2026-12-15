class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap =
            new PriorityQueue<>((a, b) -> - Long.compare(distSq(a), distSq(b)));

        for (int[] point : points) {
            // 最多 size = k + 1
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = maxHeap.poll();
        }
        return res;
    }

    private long distSq(int[] p) {
        return (long) p[0] * p[0] + p[1] * p[1];
    }
}
