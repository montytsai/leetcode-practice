class KthLargest {

    private int k;
    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> -Integer.compare(a, b));

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int num: nums) {
            maxHeap.offer(num);
        }
    }
    
    public int add(int val) {
        maxHeap.offer(val);
        
        int cnt = k;
        int res = maxHeap.peek();

        PriorityQueue<Integer> temp = new PriorityQueue<>((a, b) -> -Integer.compare(a, b));
        while (!maxHeap.isEmpty() && cnt-- > 0) {
            res = maxHeap.poll();
            temp.offer(res);
        }

        maxHeap = temp;
        return res;
    }
}
