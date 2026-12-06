
import java.util.*;
public class prac258 {



    public class prac2097 {

        public static int[][] validArrangement(int[][] pairs) {

            Map<Integer, List<Integer>> graph = new HashMap<>();
            Map<Integer, Integer> degree = new HashMap<>();

            // Build directed graph
            for (int[] p : pairs) {

                int u = p[0];
                int v = p[1];

                graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

                degree.put(u, degree.getOrDefault(u, 0) + 1);
                degree.put(v, degree.getOrDefault(v, 0) - 1);
            }

            // Find starting node
            int start = pairs[0][0];

            for (int node : degree.keySet()) {
                if (degree.get(node) == 1) {
                    start = node;
                    break;
                }
            }

            // Hierholzer's Algorithm
            Stack<Integer> stack = new Stack<>();
            List<Integer> path = new ArrayList<>();

            stack.push(start);

            while (!stack.isEmpty()) {

                int node = stack.peek();

                if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                    int next = graph.get(node).remove(
                            graph.get(node).size() - 1
                    );

                    stack.push(next);

                } else {
                    path.add(stack.pop());
                }
            }

            Collections.reverse(path);

            // Build answer
            int[][] result = new int[pairs.length][2];

            for (int i = 0; i < pairs.length; i++) {
                result[i][0] = path.get(i);
                result[i][1] = path.get(i + 1);
            }

            return result;
        }

        public static void main(String[] args) {

            int[][] pairs = {
                    {5, 1},
                    {4, 5},
                    {11, 9},
                    {9, 4}
            };

            int[][] ans = validArrangement(pairs);

            System.out.println("Valid Arrangement:");

            for (int[] p : ans) {
                System.out.println(Arrays.toString(p));
            }
        }
    }

}
