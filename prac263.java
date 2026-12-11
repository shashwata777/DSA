public class prac263 {


    public class Main {

        public static boolean canMakeSubsequence(String s, String t) {

            int n = s.length();
            int m = t.length();

            if (n > m) {
                return false;
            }

            int[] prefix = new int[n + 1];
            int j = 0;

            // Prefix matching
            for (int i = 0; i < n; i++) {

                while (j < m && s.charAt(i) != t.charAt(j)) {
                    j++;
                }

                if (j < m) {
                    j++;
                    prefix[i + 1] = j;
                } else {
                    prefix[i + 1] = m + 1;
                }
            }

            int[] suffix = new int[n + 1];
            suffix[n] = m - 1;
            j = m - 1;

            // Suffix matching
            for (int i = n - 1; i >= 0; i--) {

                while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                    j--;
                }

                if (j >= 0) {
                    j--;
                    suffix[i] = j;
                } else {
                    suffix[i] = -1;
                }
            }

            // Check possible replacement positions
            for (int i = 0; i < n; i++) {

                if (prefix[i] <= suffix[i + 1]) {
                    return true;
                }
            }

            return false;
        }

        public static void main(String[] args) {

            String s = "ws";
            String t = "xwxt";

            boolean result = canMakeSubsequence(s, t);

            System.out.println(result);
        }
    }

}
