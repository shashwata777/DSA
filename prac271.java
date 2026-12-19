public class prac271 {

        public boolean isPrefixString(String s, String[] words) {

            StringBuilder sb = new StringBuilder();

            for (String word : words) {
                sb.append(word);

                if (sb.length() > s.length()) {
                    return false;
                }

                if (sb.toString().equals(s)) {
                    return true;
                }
            }

            return false;
        }

        public static void main(String[] args) {
            prac271 obj = new prac271();

            String s = "iloveleetcode";
            String[] words = {"i", "love", "leetcode", "apples"};

            System.out.println(obj.isPrefixString(s, words));
        }
    }

