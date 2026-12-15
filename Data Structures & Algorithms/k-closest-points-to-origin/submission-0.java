class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            double a2 = a[0] * a[0] + a[1] * a[1];
            double b2 = b[0] * b[0] + b[1] * b[1];
            return Double.compare(a2, b2);
        });

        for (int[] point : points) {
            heap.offer(point);
        }

        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = heap.poll();
        }
        return res;
    }
}
