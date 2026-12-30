class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (x1,x2)-> Integer.compare(x2,x1)
        );
        for(int i:stones){
            pq.offer(i);
        }
        while(pq.size()>1){
            int s1=pq.poll();
            int s2=pq.poll();
            if(s1==s2){
                continue;
            }
            if(s2<s1){
                pq.offer(s1-s2);
            }
        }
        if(pq.size()==0)return 0;
        return pq.peek();
    }
}
