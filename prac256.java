public class prac256 {


        public static int firstMatchingIndex(String s) {
            int n = s.length();

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == s.charAt(n - 1 - i)) {
                    return i;
                }
            }

            return -1;
        }

        public static void main(String[] args) {

            String s1 = "abcacbd";
            String s2 = "abc";
            String s3 = "abcdab";

            System.out.println(firstMatchingIndex(s1)); // 1
            System.out.println(firstMatchingIndex(s2)); // 1
            System.out.println(firstMatchingIndex(s3)); // -1
        }
    }


