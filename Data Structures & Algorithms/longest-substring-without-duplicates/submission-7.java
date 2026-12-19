class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLen = 0;
        // Maps character ascii value -> its most recent index in string
        HashMap<Character, Integer> positionMap = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            // If we've seen this character before AND its index is inside our current window [left, right]
            if (positionMap.containsKey(currentChar)) {
                // Ignore stale entries by taking Math.max: left only moves forward
                left = Math.max(left, positionMap.get(currentChar) + 1);
            }

            // Update/insert the character's latest index
            positionMap.put(currentChar, right);

            // Calculate max window length so far
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}