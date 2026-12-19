class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freqMap = new int[26];
        for(int i=0; i<s1.length(); i++) {
            freqMap[s1.charAt(i)-'a']++;
        }
        String result = hashFreqMap(freqMap);

        int left=0, right=0;
        int[] subStrFreqMap = new int[26];
        for(int i=0; i<s2.length(); i++) {
            char ch=s2.charAt(i);
            if (freqMap[((int)ch)-'a'] <= 0) {
                continue;
            } else {
                right=left=i;
                while(right<=s2.length()) {
                    if (right-left == s1.length() && result.equalsIgnoreCase(hashFreqMap(subStrFreqMap))) {
                        return true;
                    }
                    if (right<s2.length() && freqMap[s2.charAt(right)-'a'] > 0 && (freqMap[s2.charAt(right)-'a'] > subStrFreqMap[s2.charAt(right)-'a'])) {
                        subStrFreqMap[s2.charAt(right)-'a']++;
                    } else {
                        //left=right;
                        // reset subStrFreqMap
                        Arrays.fill(subStrFreqMap, 0);
                        break;
                    }
                    right++;
                }
            }
        }
        return false;
    }

    public String hashFreqMap(int[] freqMap) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<freqMap.length; i++) {
            sb.append(i);
        }
        return sb.toString();
    }
}
