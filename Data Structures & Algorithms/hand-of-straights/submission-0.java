class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for (int i=0; i<hand.length; i++) {
            freqMap.put(hand[i], freqMap.getOrDefault(hand[i], 0)+1);
        }
        Arrays.sort(hand);
        for(int i=0; i<hand.length; i++) {
            int start = hand[i];
            // Skip cards already completely used
            if (freqMap.get(start) == 0) {
                continue;
            }
            for(int j=0; j<groupSize; j++) {
                int ele = start+j;
                int freq = freqMap.getOrDefault(ele, -1);
                if (freq == -1) {
                    return false;
                }
                freqMap.put(ele, freq-1);
            }
        }
        return true;
    }
}
