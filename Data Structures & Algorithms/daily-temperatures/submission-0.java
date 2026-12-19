class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Pair<Integer, Integer>> s = new Stack<>();
        int[] result = new int[temperatures.length];
        for(int i=0; i<temperatures.length; i++) {
            if(!s.isEmpty() && s.peek().getKey()<temperatures[i]) {
                while(!s.isEmpty() && s.peek().getKey()<temperatures[i]) {
                    Pair<Integer, Integer> e = s.pop();
                    int index=e.getValue();
                    result[index]=i-index;
                }
            }
            s.push(new Pair(temperatures[i], i));
        }
        return result;
    }
}
