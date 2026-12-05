public class prac257 {


    public class prac3561 {

        public static String resultingString(String s) {
            StringBuilder stack = new StringBuilder();

            for (char ch : s.toCharArray()) {

                if (stack.length() > 0) {
                    char top = stack.charAt(stack.length() - 1);

                    // Check consecutive alphabet characters
                    if (Math.abs(ch - top) == 1 ||
                            Math.abs(ch - top) == 25) {

                        stack.deleteCharAt(stack.length() - 1);
                        continue;
                    }
                }

                stack.append(ch);
            }

            return stack.toString();
        }

        public static void main(String[] args) {

            String s1 = "abc";
            String s2 = "adcb";
            String s3 = "zadb";

            System.out.println(resultingString(s1)); // c
            System.out.println(resultingString(s2)); // ""
            System.out.println(resultingString(s3)); // db
        }
    }

}
