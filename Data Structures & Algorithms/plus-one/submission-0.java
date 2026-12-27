class Solution {
    public int[] plusOne(int[] digits) {
        int[] res = new int[digits.length + 1];
        int carry = 1;

        for (int i = digits.length; i > 0; i--) {
            int sum = digits[i - 1] + carry;
            carry = sum / 10;
            res[i] = sum % 10;
        }

        res[0] = carry;

        if (res[0] == 0) {
            return Arrays.copyOfRange(res, 1, res.length);
        }

        return res;
    }
}
