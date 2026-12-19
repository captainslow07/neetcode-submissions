class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0, right=0, len=0, maxLen=0;
        HashMap<Integer, Integer> positionMap = new HashMap<>();
        while (left<=right && right<s.length()) {
            // Keep moving unless you find a duplicate
            while(right<s.length() && !positionMap.containsKey((int)s.charAt(right))) {
                positionMap.put((int)s.charAt(right), right);
                right++;
            }
            //System.out.println("1:" + positionMap + " ;left:" + left + " ;right:" + right);
            if (right>=s.length()) {
                maxLen=Math.max(maxLen, right-left);
                break;
            }
            // Update max length as soon as you find a duplicate character
            maxLen=Math.max(maxLen, right-left);
            // Clear all pairs (k, v) from dict where v<left;
            left=positionMap.get((int)s.charAt(right))+1;
            positionMap.put((int)s.charAt(right), right);
            right++;
            final int currentLeft = left;
            positionMap.entrySet().removeIf(entry -> entry.getValue()<currentLeft);
            //System.out.println("2:" + positionMap + " ;left:" + left + " ;right:" + right);
        }
        return maxLen;
    }
}
