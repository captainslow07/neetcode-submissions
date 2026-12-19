class Solution {
    public boolean isValidSudoku(char[][] board) {
        // 1. Check rows
        for(int i=0; i<board.length; i++) {
            // Get row i
            int[] seq = getSubBoxStream(board, i, i+1, 0, 9);
            if (!isValidSequence(seq)) {
                return false;
            } 
        }
        // 2. Check columns
        for(int i=0; i<board.length; i++) {
            // Get column i
            int[] seq = getSubBoxStream(board, 0, 9, i, i+1);
            if (!isValidSequence(seq)) {
                return false;
            } 
        }
        // 3. Check sub-boxes
        for(int i=0; i<9; i+=3) {
            for(int j=0; j<9; j+=3) {
                // Get box starting at (i, j)
                int[] seq = getSubBoxStream(board, i, i+3, j, j+3);
                if (!isValidSequence(seq)) {
                    return false;
                } 
            }
        }
        return true;
    }

    public int[] getSubBoxStream(char[][] board, int rowStart, int rowEnd, int colStart, int colEnd) {
        return Arrays.stream(board, rowStart, rowEnd)
            .flatMapToInt(row -> 
                IntStream.range(colStart, colEnd)
                    .filter(i -> row[i] != '.')
                    .map(i -> row[i] - '0'))
            .toArray();
    }

    public boolean isValidSequence(int[] arr) {
        int[] freq = new int[9];
        for(int i=0; i<arr.length; i++) {
            freq[arr[i]-1]++;
            if (freq[arr[i]-1] > 1) {
                return false;
            }
        }
        return true;
    }
}
