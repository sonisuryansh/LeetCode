class Solution {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int area = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int h = grid[i][j];
                if (h > 0) {
                    // vertical contribution
                    area += h * 6 - 2 * (h - 1);

                    // right neighbor
                    if (j + 1 < n) {
                        area -= 2 * Math.min(h, grid[i][j + 1]);
                    }

                    // bottom neighbor
                    if (i + 1 < n) {
                        area -= 2 * Math.min(h, grid[i + 1][j]);
                    }
                }
            }
        }
        return area;
    }
}
