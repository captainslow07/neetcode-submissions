class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Build frequency map
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
            int occ = 0;
            if (freq.containsKey(nums[i])) {
                occ = freq.get(nums[i])+1;
            } else {
                occ = 1;
            }
            freq.put(nums[i],occ);
        }
        // Build a list of pairs (num, num_freq)
        List<Pair<Integer, Integer>> x = new ArrayList<>();
        for(Map.Entry<Integer, Integer> map : freq.entrySet()) {
            int a = map.getKey();
            int b = map.getValue();
            x.add(new Pair<>(a,b));
        }
        // Sort by frequency
        Collections.sort(x, new Comparator<Pair<Integer, Integer>>(){
            public int compare(Pair<Integer, Integer> p1, Pair<Integer, Integer> p2) {
                return p1.getValue() - p2.getValue();
            }
        });
        // Find top k items
        List<Integer> output = new ArrayList<>();
        int y = x.size() > k? x.size()-k:0;
        for(int i=x.size()-1; i>=y; i--) {
            output.add(x.get(i).getKey());
        }
        return output.stream().mapToInt(i->i).toArray();
    }
}
