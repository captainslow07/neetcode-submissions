class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> freqMap = new HashMap<>();
        int maxLen=0, left=0, maxFreq=0;
        for(int right=0; right<s.length(); right++) {
            char ch=s.charAt(right);
            int freq=freqMap.getOrDefault(ch, 0)+1;
            freqMap.put(ch, freq);
            // Get current maxFreq and maxFreqCh for window [left, right]
            if(freq>maxFreq) {
                maxFreq=freq;
            }
            int cost=(right-left+1)-maxFreq;
            
            if (cost>k) {
                // Remove the leftmost Character
                char leftmost=s.charAt(left);
                int leftmostFreq=freqMap.getOrDefault(leftmost, 0);
                freqMap.put(leftmost, leftmostFreq-1);
                left++;
            }
            maxLen=Math.max(maxLen, right-left+1);
        }
        return maxLen;
    }
}
