class Solution {
    public final char delimiter = '#';
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<strs.size(); i++) {
            String s = strs.get(i);
            sb.append(s.length());
            sb.append(delimiter);
            sb.append(s);
            sb.append(delimiter);
        }
        String t = sb.toString();
        //System.out.println(t);
        return t;
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int i=0;
        while(i<str.length()) {
            char ch = str.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int j=i;
                while(str.charAt(j) != delimiter) {
                    j++;
                }
                int size = Integer.parseInt(str.substring(i, j));
                String a = str.substring(j+1, j+1+size);
                i=j+1+size;
                strs.add(a);
            }
            i++;
        }
        return strs;
    }
}
