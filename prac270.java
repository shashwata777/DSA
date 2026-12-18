

import java.util.Arrays;
public class prac270 {


        static class Line {
            long m, b;

            Line(long m, long b) {
                this.m = m;
                this.b = b;
            }

            long value(long x) {
                return m * x + b;
            }
        }

        static class LiChaoTree {

            long[] xs;
            Line[] tree;
            int n;

            LiChaoTree(long[] xs) {
                this.xs = xs;
                this.n = xs.length;
                this.tree = new Line[4 * n + 5];
            }

            void add(Line line) {
                add(line, 1, 0, n - 1);
            }

            void add(Line line, int node, int l, int r) {

                if (tree[node] == null) {
                    tree[node] = line;
                    return;
                }

                int mid = (l + r) / 2;

                boolean leftBetter =
                        line.value(xs[l]) < tree[node].value(xs[l]);

                boolean midBetter =
                        line.value(xs[mid]) < tree[node].value(xs[mid]);

                if (midBetter) {
                    Line temp = tree[node];
                    tree[node] = line;
                    line = temp;
                }

                if (l == r) return;

                if (leftBetter != midBetter) {
                    add(line, node * 2, l, mid);
                } else {
                    add(line, node * 2 + 1, mid + 1, r);
                }
            }

            long query(int index) {
                return query(index, 1, 0, n - 1);
            }

            long query(int index, int node, int l, int r) {

                long ans = Long.MAX_VALUE;

                if (tree[node] != null) {
                    ans = tree[node].value(xs[index]);
                }

                if (l == r) return ans;

                int mid = (l + r) / 2;

                if (index <= mid) {
                    return Math.min(ans,
                            query(index, node * 2, l, mid));
                } else {
                    return Math.min(ans,
                            query(index, node * 2 + 1, mid + 1, r));
                }
            }
        }

        public long minimumCost(int[] nums, int[] cost, int k) {

            int n = nums.length;

            long[] p = new long[n + 1];
            long[] c = new long[n + 1];

            for (int i = 0; i < n; i++) {
                p[i + 1] = p[i] + nums[i];
                c[i + 1] = c[i] + cost[i];
            }

            long INF = Long.MAX_VALUE / 4;

            long[] prev = new long[n + 1];
            long[] curr = new long[n + 1];

            Arrays.fill(prev, INF);
            prev[0] = 0;

            long answer = INF;

            for (int t = 1; t <= n; t++) {

                Arrays.fill(curr, INF);

                int len = n - t + 1;
                long[] xs = new long[len];

                for (int i = t; i <= n; i++) {
                    xs[i - t] = p[i] + (long) k * t;
                }

                LiChaoTree cht = new LiChaoTree(xs);

                for (int i = t; i <= n; i++) {

                    int j = i - 1;

                    if (prev[j] != INF) {
                        cht.add(new Line(-c[j], prev[j]));
                    }

                    long best = cht.query(i - t);

                    curr[i] = best
                            + (p[i] + (long) k * t) * c[i];
                }

                answer = Math.min(answer, curr[n]);

                long[] temp = prev;
                prev = curr;
                curr = temp;
            }

            return answer;
        }

        public static void main(String[] args) {

            prac270 obj = new prac270();

            int[] nums = {3, 1, 4};
            int[] cost = {4, 6, 6};
            int k = 1;

            System.out.println(
                    obj.minimumCost(nums, cost, k)
            );
        }
    }
