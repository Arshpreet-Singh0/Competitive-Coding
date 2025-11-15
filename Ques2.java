import java.util.Arrays;

class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length, m = obstacleGrid[0].length;

        int dp[][] = new int[n][m];

        for(int a[] : dp){
            Arrays.fill(a, -1);
        }

        return ways(0, 0, obstacleGrid, dp);
    }

    public int ways(int i, int j, int g[][], int dp[][]){
        if(i>=g.length || j>=g[0].length || g[i][j]==1){
            return 0;
        }

        if(i==g.length-1 && j==g[0].length-1){
            return 1;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        
        return dp[i][j] = ways(i+1, j, g, dp) +  ways(i, j+1, g, dp);
    }
}