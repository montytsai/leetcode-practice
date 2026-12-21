class MedianFinder {

    private PriorityQueue<Integer> lower; // 存較小的一半
    private PriorityQueue<Integer> upper; // 存較大的一半

    public MedianFinder() {
        lower = new PriorityQueue<>(Collections.reverseOrder());
        upper = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.peek()) {
            lower.offer(num);
        } else {
            upper.offer(num);
        }

        if (lower.size() < upper.size()) {
            lower.offer(upper.poll());
        } else if (lower.size() > upper.size() + 1) {
            upper.offer(lower.poll());
        }
    }

    public double findMedian() {
        if (lower.size() == upper.size()) {
            double median = lower.peek();
            median += upper.peek();
            return median / 2;
        } else {
            return lower.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */