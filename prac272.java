public class prac272 {

        public long subArrayRanges(int[] nums) {

            int n = nums.length;
            long sum = 0;

            for (int i = 0; i < n; i++) {

                int min = nums[i];
                int max = nums[i];

                for (int j = i; j < n; j++) {

                    min = Math.min(min, nums[j]);
                    max = Math.max(max, nums[j]);

                    sum += (long) max - min;
                }
            }

            return sum;
        }

        public static void main(String[] args) {

            prac272 obj = new prac272();

            int[] nums = {1, 2, 3};

            System.out.println(obj.subArrayRanges(nums));
        }
    }


