class Solution {
    public int hammingWeight(int n) {
        int count=0;
        while(n>1) {
            // if remainder is 0, it does not do anything to count
            count += (n%2);
            n=n/2;
        }
        return (n==1)?count+1:count;
    }
}
