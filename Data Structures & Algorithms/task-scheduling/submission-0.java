class Solution {
    public int leastInterval(char[] tasks, int n) {
        // Base Case
        if (n==0) return tasks.length;
        if (tasks.length==1) return tasks.length;

        int maxFreq=0, countMax=0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i=0; i<tasks.length; i++) {
            map.put(tasks[i], 1+map.getOrDefault(tasks[i], 0));
            if (map.get(tasks[i]) > maxFreq) {
                maxFreq = map.get(tasks[i]);
            }
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            //System.out.println(entry.getKey() + " = " + entry.getValue());
            if (entry.getValue() == maxFreq) {
                countMax++;
            }
        }
        return Math.max(tasks.length, countMax+(n+1)*(maxFreq-1));
    }
}
