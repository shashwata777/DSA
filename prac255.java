
import java.util.*;
public class prac255 {



    public class Main {

        public static int[] sortItems(int n, int m, int[] group,
                                      List<List<Integer>> beforeItems) {

            // Step 1: Assign unique groups to ungrouped items
            for (int i = 0; i < n; i++) {
                if (group[i] == -1) {
                    group[i] = m++;
                }
            }

            // Step 2: Create graphs
            List<List<Integer>> groupGraph = new ArrayList<>();
            List<List<Integer>> itemGraph = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                groupGraph.add(new ArrayList<>());
            }

            for (int i = 0; i < n; i++) {
                itemGraph.add(new ArrayList<>());
            }

            int[] groupIndegree = new int[m];
            int[] itemIndegree = new int[n];

            // Step 3: Build dependency graphs
            for (int i = 0; i < n; i++) {
                for (int prev : beforeItems.get(i)) {

                    if (group[prev] == group[i]) {
                        itemGraph.get(prev).add(i);
                        itemIndegree[i]++;
                    } else {
                        groupGraph.get(group[prev]).add(group[i]);
                        groupIndegree[group[i]]++;
                    }
                }
            }

            // Step 4: Topological sort of groups
            List<Integer> sortedGroups =
                    topoSort(groupGraph, groupIndegree);

            if (sortedGroups.size() != m) {
                return new int[0];
            }

            // Step 5: Store items group-wise
            List<List<Integer>> groupItems = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                groupItems.add(new ArrayList<>());
            }

            for (int i = 0; i < n; i++) {
                groupItems.get(group[i]).add(i);
            }

            // Step 6: Sort items within each group
            List<Integer> result = new ArrayList<>();

            for (int g : sortedGroups) {

                Queue<Integer> queue = new LinkedList<>();

                for (int item : groupItems.get(g)) {
                    if (itemIndegree[item] == 0) {
                        queue.offer(item);
                    }
                }

                int count = 0;

                while (!queue.isEmpty()) {
                    int curr = queue.poll();

                    result.add(curr);
                    count++;

                    for (int next : itemGraph.get(curr)) {
                        itemIndegree[next]--;

                        if (itemIndegree[next] == 0) {
                            queue.offer(next);
                        }
                    }
                }

                if (count != groupItems.get(g).size()) {
                    return new int[0];
                }
            }

            // Step 7: Convert result into array
            int[] ans = new int[n];

            for (int i = 0; i < n; i++) {
                ans[i] = result.get(i);
            }

            return ans;
        }

        // Kahn's Algorithm
        private static List<Integer> topoSort(
                List<List<Integer>> graph, int[] indegree) {

            Queue<Integer> queue = new LinkedList<>();
            List<Integer> result = new ArrayList<>();

            for (int i = 0; i < indegree.length; i++) {
                if (indegree[i] == 0) {
                    queue.offer(i);
                }
            }

            while (!queue.isEmpty()) {
                int curr = queue.poll();
                result.add(curr);

                for (int next : graph.get(curr)) {
                    indegree[next]--;

                    if (indegree[next] == 0) {
                        queue.offer(next);
                    }
                }
            }

            return result;
        }

        public static void main(String[] args) {

            int n = 8;
            int m = 2;

            int[] group = {-1, -1, 1, 0, 0, 1, 0, -1};

            List<List<Integer>> beforeItems = new ArrayList<>();

            beforeItems.add(new ArrayList<>());
            beforeItems.add(Arrays.asList(6));
            beforeItems.add(Arrays.asList(5));
            beforeItems.add(Arrays.asList(6));
            beforeItems.add(Arrays.asList(3, 6));
            beforeItems.add(new ArrayList<>());
            beforeItems.add(new ArrayList<>());
            beforeItems.add(new ArrayList<>());

            int[] answer = sortItems(n, m, group, beforeItems);

            System.out.println(Arrays.toString(answer));
        }
    }

}
