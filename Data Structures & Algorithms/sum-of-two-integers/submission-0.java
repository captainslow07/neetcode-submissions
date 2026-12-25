class Solution {
    public int getSum(int a, int b) {
        int result = 0;
        int carry = 0;

        for (int i = 0; i < 32; i++) {
            // Extract last bit
            int a_bit = a & 1;
            int b_bit = b & 1;

            // Add bits along with previous carry
            int sum = a_bit ^ b_bit ^ carry;

            // Calculate carry for next bit
            carry = (a_bit & b_bit) | (a_bit & carry) | (b_bit & carry);

            // Push sum to its correct position in result
            result = result | (sum << i);

            // Move to next bit; using >>> to add 0s while shifting
            a = a >>> 1;
            b = b >>> 1;
        }

        return result;
    }
}