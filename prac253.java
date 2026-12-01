public class prac253 {

        public static int nthUglyNumber(int n, int a, int b, int c) {

            long low = 1;
            long high = 2000000000L;

            long ab = lcm(a, b);
            long bc = lcm(b, c);
            long ac = lcm(a, c);
            long abc = lcm(ab, c);

            while (low < high) {

                long mid = low + (high - low) / 2;

                long count = mid / a
                        + mid / b
                        + mid / c
                        - mid / ab
                        - mid / bc
                        - mid / ac
                        + mid / abc;

                if (count >= n) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            return (int) low;
        }

        public static long gcd(long a, long b) {
            while (b != 0) {
                long temp = b;
                b = a % b;
                a = temp;
            }
            return a;
        }

        public static long lcm(long a, long b) {
            return (a / gcd(a, b)) * b;
        }

        public static void main(String[] args) {

            System.out.println(nthUglyNumber(3, 2, 3, 5));
            System.out.println(nthUglyNumber(4, 2, 3, 4));
            System.out.println(nthUglyNumber(5, 2, 11, 13));
        }
    }

