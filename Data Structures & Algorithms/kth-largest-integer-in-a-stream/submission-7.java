class KthLargest {
    private final PriorityQueue<Integer> pq = new PriorityQueue<>();
    private final int size;
    public KthLargest(int k, int[] nums) {
        size=k;
        for(int i:nums){
            add(i);
        }
    }
    
    public int add(int val) {
        if (pq.size() == size && val <= pq.peek()) {
        return pq.peek();
    }
        pq.offer(val);
            if(pq.size()>size){
                pq.poll();
            }
        return pq.peek();
    }
}
