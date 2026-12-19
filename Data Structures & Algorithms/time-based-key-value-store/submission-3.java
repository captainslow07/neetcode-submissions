class TimeMap {

    HashMap<String, List<Pair<Integer, String>>> map; 

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<Integer, String>> x = map.getOrDefault(key, new ArrayList<Pair<Integer, String>>());
        x.add(new Pair(timestamp, value));
        map.put(key,x);
    }
    
    public String get(String key, int timestamp) {
        List<Pair<Integer, String>> x = map.getOrDefault(key, new ArrayList<Pair<Integer, String>>());
        //System.out.println("Looking for key:" + key + "; timestamp:" + timestamp + "; in list:" + x);
        return x.size() == 0 ? "":binarySearch(x, timestamp); 
    }

    private String binarySearch(List<Pair<Integer, String>> list, int target) {

        if (list.size() == 1) {
            //System.out.println("Returning first element with timestamp: " + list.get(0).getKey() + " and target: " + target);
            return list.get(0).getKey()<=target ? list.get(0).getValue() : "";
        }

        int left = 0, right = list.size()-1;
        Pair<Integer,String> prev=new Pair(Integer.MIN_VALUE, "");

        while(left <= right) {
            int mid = left+((right-left)/2);
            Pair<Integer, String> midPair = list.get(mid);
            //System.out.println("[" + left + "," + right + "]" + " " + midPair);
            if (midPair.getKey() == target) {
                prev=midPair;
                break;
            }
            // Mid Pair cannot be the answer here because this timestamp > target_timestamp
            else if (midPair.getKey()>target) { 
                right=mid-1;
            }
            else if (midPair.getKey()<target) {
                if(prev.getKey()<midPair.getKey()) {
                    prev=midPair;
                }
                left=mid+1;
            }
        }
        return prev.getValue();
    }
}
