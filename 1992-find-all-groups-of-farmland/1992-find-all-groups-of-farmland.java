import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    // (i, j) is top-left corner
                    int r2 = i, c2 = j;
                    
                    // Find bottom-most row of this group
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }
                    
                    // Find right-most column of this group
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }
                    
                    // Mark entire rectangle as visited (set to 0)
                    for (int r = i; r <= r2; r++) {
                        for (int c = j; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }
                    
                    result.add(new int[]{i, j, r2, c2});
                }
            }
        }
        
        return result.toArray(new int[result.size()][]);
    }
}