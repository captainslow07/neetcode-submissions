class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Pair<Integer, Integer>> x = new ArrayList<>();
        for (int i=0; i<nums.length; i++) {
            x.add(new Pair(nums[i], i));
        }
        Collections.sort(x, new Comparator<Pair>() {
            public int compare(Pair p1, Pair p2) {
                return (Integer)p1.getKey() - (Integer)p2.getKey();
            }
        });
        int i=0, j=nums.length-1;
        while (i<j) {
            int x_i = x.get(i).getKey();
            int x_j = x.get(j).getKey();

            if (x_i + x_j > target) {
                j--;
            } else if (x_i + x_j < target) {
                i++;
            } else {
                break;
            }
        }
        int a=x.get(i).getValue(), b=x.get(j).getValue();
        int[] output = a<b? new int[]{a,b}: new int[]{b,a};
        return output;
    }
}
