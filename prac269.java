public class prac269 {

        public int longestArithmetic(int[] nums) {

            int n = nums.length;

            int[] left = new int[n];
            int[] right = new int[n];

            for (int i = 0; i < n; i++) {
                left[i] = 1;

                if (i > 0) {
                    left[i] = 2;

                    if (i > 1 &&
                            (long) nums[i] - nums[i - 1] ==
                                    (long) nums[i - 1] - nums[i - 2]) {

                        left[i] = left[i - 1] + 1;
                    }
                }
            }

            for (int i = n - 1; i >= 0; i--) {
                right[i] = 1;

                if (i < n - 1) {
                    right[i] = 2;

                    if (i + 2 < n &&
                            (long) nums[i + 1] - nums[i] ==
                                    (long) nums[i + 2] - nums[i + 1]) {

                        right[i] = right[i + 1] + 1;
                    }
                }
            }

            int ans = 2;

            for (int i = 0; i < n; i++) {
                ans = Math.max(ans, left[i]);
            }

            for (int i = 0; i < n; i++) {

                int L = (i > 0) ? left[i - 1] : 0;
                int R = (i < n - 1) ? right[i + 1] : 0;

                if (L > 0) {
                    ans = Math.max(ans, L + 1);
                }

                if (R > 0) {
                    ans = Math.max(ans, R + 1);
                }

                if (L >= 2 && R >= 2) {
                    long d1 = (long) nums[i - 1] - nums[i - 2];
                    long d2 = (long) nums[i + 2] - nums[i + 1];

                    if (d1 == d2 &&
                            (long) nums[i + 1] - nums[i - 1] == 2 * d1) {
                        ans = Math.max(ans, L + R + 1);
                    }
                }

                if (L >= 2 && R >= 1) {
                    long d = (long) nums[i - 1] - nums[i - 2];

                    if ((long) nums[i + 1] - nums[i - 1] == 2 * d) {
                        ans = Math.max(ans, L + 2);
                    }
                }

                if (R >= 2 && L >= 1) {
                    long d = (long) nums[i + 2] - nums[i + 1];

                    if ((long) nums[i + 1] - nums[i - 1] == 2 * d) {
                        ans = Math.max(ans, R + 2);
                    }
                }

                if (L == 1 && R == 1) {
                    long difference = (long) nums[i + 1] - nums[i - 1];

                    if (difference % 2 == 0) {
                        ans = Math.max(ans, 3);
                    }
                }
            }

            return ans;
        }

        public static void main(String[] args) {

            prac269 obj = new prac269();

            int[] nums1 = {9, 7, 5, 10, 1};
            int[] nums2 = {1, 2, 6, 7};

            System.out.println(obj.longestArithmetic(nums1));
            System.out.println(obj.longestArithmetic(nums2));
        }
    

}
