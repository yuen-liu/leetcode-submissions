class MedianFinder {

    private PriorityQueue<Integer> low;
    private PriorityQueue<Integer> high;

    public MedianFinder() {
        low = new PriorityQueue<>((a, b) -> b - a); // max heap
        high = new PriorityQueue<>(); // min heap
    }
    
    public void addNum(int num) {
        // 1. add the number to low
        low.add(num);
        // 2. move low's top (biggest) -> high
        int prev = low.poll();
        high.add(prev);
        // 3. if high bigger than low -> move top back to low
        if (high.size() > low.size()) {
            prev = high.poll();
            low.add(prev);
        }
    }
    
    public double findMedian() {
        if (low.isEmpty() && high.isEmpty()) return 0;

        if (low.size() == high.size()) return ((low.peek()
            + high.peek()) / 2.0);
        
        if (low.size() > high.size()) return low.peek();
        return high.peek();
    }
}
