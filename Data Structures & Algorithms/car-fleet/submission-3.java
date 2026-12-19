class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int gp=0;
        List<Pair<Integer, Integer>> arr = new ArrayList<>();
        for(int i=0; i<position.length; i++) {
            arr.add(new Pair(position[i], speed[i]));
        }
        // Sort based on starting position
        Collections.sort(arr, new Comparator<Pair<Integer, Integer>>(){
            public int compare(Pair p1, Pair p2) {
                return (int)p1.getKey()-(int)p2.getKey();
            }
        });

        double lastTime=-1;
        int fleets=0;
        for(int i=arr.size()-1; i>=0; i--) {
            int pos=arr.get(i).getKey();
            int sp=arr.get(i).getValue();
            double time = (1.0*(target-pos))/(1.0*sp);
            if (time > lastTime) {
                fleets++;
                lastTime=time;
            }
        }
        return fleets;
    }
}
