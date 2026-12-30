class KthLargest {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int size;
    public KthLargest(int k, int[] nums) {
        size=k;
        for(int i:nums){
            add(i);
        }
    }
    
    public int add(int val) {
        pq.offer(val);
            if(pq.size()>size){
                pq.poll();
            }
        return pq.peek();
    }
}
