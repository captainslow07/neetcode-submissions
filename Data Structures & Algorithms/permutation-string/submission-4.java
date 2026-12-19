class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] freqMap = new int[26];
        int[] windowFreqMap = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freqMap[s1.charAt(i) - 'a']++;
        }

        int windowSize = s1.length();

        // Build the first window
        for (int i = 0; i < windowSize; i++) {
            windowFreqMap[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(freqMap, windowFreqMap)) {
            return true;
        }

        // Slide the window
        for (int right = windowSize; right < s2.length(); right++) {
            int entering = s2.charAt(right) - 'a';
            int leaving = s2.charAt(right - windowSize) - 'a';

            windowFreqMap[entering]++;
            windowFreqMap[leaving]--;

            if (Arrays.equals(freqMap, windowFreqMap)) {
                return true;
            }
        }

        return false;
    }
}