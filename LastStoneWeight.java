class Solution {
    public int lastStoneWeight(int[] stones) {
        if (stones.length==1) return stones[0];
        
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

Arrays.stream(stones).forEach(pq::offer);
while (pq.size() >= 2) {
    int y = pq.poll();
    int x = pq.poll();

    if (x != y) {
        y = y - x;
        pq.offer(y);
    }
}

if (pq.size() == 1) {
    return pq.poll();
} 
    return 0;

    }
}
