class KthLargest {

    private PriorityQueue<Integer> minheap;
    int myk;

    public KthLargest(int k, int[] nums) {
        minheap = new PriorityQueue<>((a, b) -> a - b);
        myk = k;

        for (int num : nums) {
            add(num);
        }
    }
    
    public int add(int val) {
        minheap.add(val);

        if (minheap.size() > myk) minheap.poll();

        return minheap.peek();
    }
}
