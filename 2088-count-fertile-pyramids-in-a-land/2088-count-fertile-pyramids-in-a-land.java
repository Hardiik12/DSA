class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] down = new int[m][n];
        int[][] up = new int[m][n];
        
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    down[i][j] = 0;
                } else {
                    if (i + 1 < m && j - 1 >= 0 && j + 1 < n && grid[i+1][j] == 1) {
                        down[i][j] = 1 + Math.min(down[i + 1][j - 1], down[i + 1][j + 1]);
                    } else {
                        down[i][j] = 1;
                    }
                }
            }
        }
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    up[i][j] = 0;
                } else {
                    if (i - 1 >= 0 && j - 1 >= 0 && j + 1 < n && grid[i-1][j] == 1) {
                        up[i][j] = 1 + Math.min(up[i - 1][j - 1], up[i - 1][j + 1]);
                    } else {
                        up[i][j] = 1;
                    }
                }
            }
        }
        
        long total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (down[i][j] >= 2) total += down[i][j] - 1;
                if (up[i][j] >= 2) total += up[i][j] - 1;
            }
        }
        
        return (int) total;
    }
}