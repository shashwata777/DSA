
public class prac266 {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        // Count normal pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(
                                dp[i + 1][j - 1],
                                Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        // Count inverse pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    if (i == 0 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(
                                dp[i - 1][j - 1],
                                Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

        prac266 sol = new prac266();

        int[][] grid1 = {
                {0, 1, 1, 0},
                {1, 1, 1, 1}
        };

        int[][] grid2 = {
                {1, 1, 1},
                {1, 1, 1}
        };

        int[][] grid3 = {
                {1, 1, 1, 1, 0},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1},
                {0, 1, 0, 0, 1}
        };

        System.out.println(sol.countPyramids(grid1));
        System.out.println(sol.countPyramids(grid2));
        System.out.println(sol.countPyramids(grid3));
    }
}
