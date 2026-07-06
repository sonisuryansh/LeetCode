class Solution {
    public int projectionArea(int[][] grid) {
        int n = grid.length;
        int area = 0;

        // XY projection (top view)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0) {
                    area++;
                }
            }
        }

        // YZ projection (front view)
        for (int i = 0; i < n; i++) {
            int rowMax = 0;
            for (int j = 0; j < n; j++) {
                rowMax = Math.max(rowMax, grid[i][j]);
            }
            area += rowMax;
        }

        // ZX projection (side view)
        for (int j = 0; j < n; j++) {
            int colMax = 0;
            for (int i = 0; i < n; i++) {
                colMax = Math.max(colMax, grid[i][j]);
            }
            area += colMax;
        }

        return area;
    }
}
