class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Build frequency map (O(N))
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Use a Min-Heap (PriorityQueue) to find the Top K frequencies (O(M log K))
        // The heap stores pairs of (frequency, number). Since it's a MIN-heap, the smallest frequency is at the top.
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
            (e1, e2) -> e1.getValue() - e2.getValue() // Compare based on frequency (the value)
        );

        // Iterate through the map entries and manage the heap
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(entry); // Add the current entry to the heap

            // If the heap size exceeds k, remove the smallest element
            if (minHeap.size() > k) {
                minHeap.poll(); // Removes the least frequent element currently in the top K set
            }
        }

        // Step 3: Extract the results from the heap (O(K log K))
        int[] result = new int[k];
        int index = k - 1;
        while (!minHeap.isEmpty()) {
            Map.Entry<Integer, Integer> entry = minHeap.poll();
            result[index] = entry.getKey();
            index--;
        }

        return result;
    }
}