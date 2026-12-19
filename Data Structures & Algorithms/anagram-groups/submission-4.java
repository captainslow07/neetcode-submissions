class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> output = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i=0; i<strs.length; i++) {
            String hash = getHash(strs[i]);
            if (map.containsKey(hash)) {
                map.get(hash).add(strs[i]);
            } else {
                map.put(hash, new ArrayList<>(Arrays.asList(strs[i])));
            }
        }
        for (Map.Entry<String, List<String>> entry:map.entrySet()) {
            output.add(entry.getValue());
        }
        return output;
    }

    public String getHash(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
