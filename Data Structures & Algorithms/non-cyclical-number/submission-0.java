class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> h = new HashSet<>();
        while(n!=1) {
            h.add(n);
            n = getSumOfSquares(n);
            if (h.contains(n)) {
                return false;
            }
        }
        return true;
    }

    private int getSumOfSquares(int n) {
        int sum=0;
        while(n!=0) {
            int rem = n%10;
            sum = sum + (rem*rem);
            n = n/10;
        }
        return sum;
    }
}
