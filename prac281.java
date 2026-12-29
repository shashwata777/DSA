
import java.util.*;
public class prac281 {


    public class Main {

        public static int maxProfit(int n, int[][] edges, int[] score) {

            int total = 1 << n;

            int[] prerequisites = new int[n];

            for (int[] edge : edges) {
                prerequisites[edge[1]] |= (1 << edge[0]);
            }

            long[] dp = new long[total];

            Arrays.fill(dp, Long.MIN_VALUE);

            dp[0] = 0;

            for (int mask = 0; mask < total; mask++) {

                if (dp[mask] == Long.MIN_VALUE) {
                    continue;
                }

                int position = Integer.bitCount(mask) + 1;

                for (int i = 0; i < n; i++) {

                    if ((mask & (1 << i)) != 0) {
                        continue;
                    }

                    if ((prerequisites[i] & mask) != prerequisites[i]) {
                        continue;
                    }

                    int newMask = mask | (1 << i);

                    long profit = dp[mask] + (long) score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }

            return (int) dp[total - 1];
        }

        public static void main(String[] args) {

            int n = 3;

            int[][] edges = {
                    {0, 1},
                    {0, 2}
            };

            int[] score = {1, 6, 3};

            int result = maxProfit(n, edges, score);

            System.out.println("Maximum Profit: " + result);
        }
    }

}
