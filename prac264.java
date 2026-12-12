public class prac264 {


    public class Main {

        public static long maxProduct(int[] nums) {

            int n = nums.length;

            long max1 = Long.MIN_VALUE;
            long max2 = Long.MIN_VALUE;

            long min1 = Long.MAX_VALUE;
            long min2 = Long.MAX_VALUE;

            for (int num : nums) {

                if (num > max1) {
                    max2 = max1;
                    max1 = num;
                } else if (num > max2) {
                    max2 = num;
                }

                if (num < min1) {
                    min2 = min1;
                    min1 = num;
                } else if (num < min2) {
                    min2 = num;
                }
            }

            long x = 100000L;

            long ans = Math.max(
                    x * max1 * max2,
                    x * min1 * min2
            );

            ans = Math.max(ans, -x * max1 * min1);
            ans = Math.max(ans, -x * max2 * min2);

            return ans;
        }

        public static void main(String[] args) {

            int[] nums1 = {-5, 7, 0};
            int[] nums2 = {-4, -2, -1, -3};
            int[] nums3 = {0, 10, 0};

            System.out.println(maxProduct(nums1)); // 3500000
            System.out.println(maxProduct(nums2)); // 1200000
            System.out.println(maxProduct(nums3)); // 0
        }
    }

}
