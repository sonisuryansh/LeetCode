class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int startR = 0, endR = matrix.length - 1;
        int startC = 0, endC = matrix[0].length - 1;

        while (startR <= endR && startC <= endC) {

            // Top
            for (int j = startC; j <= endC; j++) {
                result.add(matrix[startR][j]);
            }

            // Right
            for (int i = startR + 1; i <= endR; i++) {
                result.add(matrix[i][endC]);
            }

            // Bottom
            if (startR < endR) {
                for (int j = endC - 1; j >= startC; j--) {
                    result.add(matrix[endR][j]);
                }
            }

            // Left
            if (startC < endC) {
                for (int i = endR - 1; i > startR; i--) {
                    result.add(matrix[i][startC]);
                }
            }

            startR++;
            endR--;
            startC++;
            endC--;
        }

        return result;
    }
}
