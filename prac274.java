
import java.util.Arrays;

public class prac274 {

        public int minDeletion(String s, int k) {

            int[] freq = new int[26];

            // Count frequency of each character
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
            }

            // Collect non-zero frequencies
            int[] arr = new int[26];
            int count = 0;

            for (int f : freq) {
                if (f > 0) {
                    arr[count++] = f;
                }
            }

            // If distinct characters <= k
            if (count <= k) {
                return 0;
            }

            // Sort frequencies
            Arrays.sort(arr, 0, count);

            int deletions = 0;

            // Remove least frequent characters
            for (int i = 0; i < count - k; i++) {
                deletions += arr[i];
            }

            return deletions;
        }

        public static void main(String[] args) {

            prac274 obj = new prac274();

            String s = "yyyzz";
            int k = 1;

            int result = obj.minDeletion(s, k);

            System.out.println("Minimum Deletions: " + result);
        }
    }


