class Solution {
    // Invert Vertically + Transpose
    public void rotate(int[][] matrix) {
        invert(matrix);
        transpose(matrix);
    }

    private void invert(int[][] matrix) {
        int n = matrix.length, temp;
        int mid = n%2==0 ? n/2 : (n-1)/2;
        for(int i=0; i<mid; i++) {
            for(int j=0; j<n; j++) {
                //System.out.println(i + " " + j); 
                temp = matrix[i][j];
                matrix[i][j] = matrix[n-i-1][j];
                matrix[n-i-1][j] = temp;
            }
        }
    }

    private void transpose(int[][] matrix) {
        int n = matrix.length, temp;
        for(int i=0; i<n; i++) {
            for(int j=i; j<n; j++) {
                temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}
