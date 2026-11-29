
import java.util.Arrays;
public class prac251 {



    public class Main {

        static class Solution {

            int[] parent;
            int[] size;

            public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

                parent = new int[n];
                size = new int[n];

                for (int i = 0; i < n; i++) {
                    parent[i] = i;
                    size[i] = 1;
                }

                boolean[] result = new boolean[requests.length];

                for (int i = 0; i < requests.length; i++) {

                    int u = requests[i][0];
                    int v = requests[i][1];

                    int rootU = find(u);
                    int rootV = find(v);

                    if (rootU == rootV) {
                        result[i] = true;
                        continue;
                    }

                    boolean valid = true;

                    for (int[] r : restrictions) {

                        int x = find(r[0]);
                        int y = find(r[1]);

                        if ((x == rootU && y == rootV) ||
                                (x == rootV && y == rootU)) {

                            valid = false;
                            break;
                        }
                    }

                    if (valid) {
                        union(rootU, rootV);
                        result[i] = true;
                    }
                }

                return result;
            }

            private int find(int x) {
                if (parent[x] != x) {
                    parent[x] = find(parent[x]);
                }
                return parent[x];
            }

            private void union(int a, int b) {

                int rootA = find(a);
                int rootB = find(b);

                if (rootA == rootB) return;

                if (size[rootA] < size[rootB]) {
                    int temp = rootA;
                    rootA = rootB;
                    rootB = temp;
                }

                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
        }

        public static void main(String[] args) {

            Solution sol = new Solution();

            int n = 3;

            int[][] restrictions = {
                    {0, 1}
            };

            int[][] requests = {
                    {0, 2},
                    {2, 1}
            };

            boolean[] ans = sol.friendRequests(n, restrictions, requests);

            System.out.println(Arrays.toString(ans));
        }
    }

}
