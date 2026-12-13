class KthLargest {

    int x;
    PriorityQueue<Integer> pq;

    public KthLargest(int k, int[] nums) {

        x = k;
        pq = new PriorityQueue<>();

        for (int num : nums) {
            pq.offer(num);

            if (pq.size() > x) {
                pq.poll();
            }
        }
    }

    public int add(int val) {

        pq.offer(val);

        if (pq.size() > x) {
            pq.poll();
        }

        return pq.peek();
    }
}
