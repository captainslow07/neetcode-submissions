class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        long sum = n*(n+1)/2;
        for(int i=0; i<nums.length; i++) {
            sum=sum-nums[i];
        }
        return (int)sum;
    }
}
