public class prac261 {


    public class Main {

        public static boolean matchReplacement(String s, String sub, char[][] mappings) {

            boolean[][] canReplace = new boolean[128][128];

            // Store character replacement mappings
            for (char[] mapping : mappings) {
                canReplace[mapping[0]][mapping[1]] = true;
            }

            int n = s.length();
            int m = sub.length();

            // Check all possible starting positions
            for (int i = 0; i <= n - m; i++) {

                boolean match = true;

                for (int j = 0; j < m; j++) {

                    char original = sub.charAt(j);
                    char target = s.charAt(i + j);

                    if (original == target) {
                        continue;
                    }

                    if (!canReplace[original][target]) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    return true;
                }
            }

            return false;
        }

        public static void main(String[] args) {

            String s = "fool3e7bar";
            String sub = "leet";

            char[][] mappings = {
                    {'e', '3'},
                    {'t', '7'},
                    {'t', '8'}
            };

            boolean result = matchReplacement(s, sub, mappings);

            System.out.println(result);
        }
    }

}
