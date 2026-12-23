import java.util.Arrays;
public class prac275 {




    public class Main {

        public static long appealSum(String s) {

            int[] last = new int[26];
            Arrays.fill(last, -1);

            long current = 0;
            long total = 0;

            for (int i = 0; i < s.length(); i++) {

                int ch = s.charAt(i) - 'a';

                current += i - last[ch];

                last[ch] = i;

                total += current;
            }

            return total;
        }

        public static void main(String[] args) {

            String s1 = "abbca";
            String s2 = "code";

            System.out.println(appealSum(s1)); // 28
            System.out.println(appealSum(s2)); // 20
        }
    }

}
