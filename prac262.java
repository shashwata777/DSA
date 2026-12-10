import java.util.HashMap;
public class prac262 {



    public class Main {

        public static int[] arrayChange(int[] nums, int[][] operations) {

            HashMap<Integer, Integer> map = new HashMap<>();

            // Store number and its index
            for (int i = 0; i < nums.length; i++) {
                map.put(nums[i], i);
            }

            // Apply replacement operations
            for (int[] op : operations) {

                int oldValue = op[0];
                int newValue = op[1];

                int index = map.get(oldValue);

                nums[index] = newValue;

                map.remove(oldValue);
                map.put(newValue, index);
            }

            return nums;
        }

        public static void main(String[] args) {

            int[] nums = {1, 2, 4, 6};

            int[][] operations = {
                    {1, 3},
                    {4, 7},
                    {6, 1}
            };

            int[] result = arrayChange(nums, operations);

            System.out.print("Output: ");

            for (int num : result) {
                System.out.print(num + " ");
            }
        }
    }
}
