
import java.util.*;

public class prac254 {

    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Merge connected indices
        for (List<Integer> pair : pairs) {
            union(parent, rank, pair.get(0), pair.get(1));
        }

        // Store characters in sorted order
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Construct smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    // Find with path compression
    static int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    // Union by rank
    static void union(int[] parent, int[] rank, int a, int b) {

        int rootA = find(parent, a);
        int rootB = find(parent, b);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }

    public static void main(String[] args) {

        String s = "dcab";

        List<List<Integer>> pairs = new ArrayList<>();

        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));

        String ans = smallestStringWithSwaps(s, pairs);

        System.out.println("Smallest String: " + ans);
    }
}
