class KthLargest {

    PriorityQueue<Integer> pq;
    int maxSize;

    public KthLargest(int k, int[] nums) {
        pq = new PriorityQueue<Integer>();
        maxSize = k;
        for(int i=0; i<nums.length; i++) {
            if (pq.size() < k) {
                pq.add(nums[i]);
            } else {
                int currentMin = pq.peek();
                if (nums[i] > currentMin) {
                    pq.poll();
                    pq.add(nums[i]);
                }
            }
        }
    }
    
    public int add(int val) {
        if (pq.size() < maxSize) {
            pq.add(val);
        }
        else if (val > pq.peek()) {
            pq.poll();
            pq.add(val);
        }
        return pq.peek();
    }
}
