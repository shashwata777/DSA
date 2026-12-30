

import java.util.HashMap;
import java.util.Scanner;
public class prac282 {


    public class Main {

        public static String kthDistinct(String[] arr, int k) {

            HashMap<String, Integer> map = new HashMap<>();

            // Count frequency of each string
            for (String s : arr) {
                map.put(s, map.getOrDefault(s, 0) + 1);
            }

            // Find kth distinct string
            for (String s : arr) {
                if (map.get(s) == 1) {
                    k--;

                    if (k == 0) {
                        return s;
                    }
                }
            }

            return "";
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter array size: ");
            int n = sc.nextInt();

            String[] arr = new String[n];

            System.out.println("Enter array elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.next();
            }

            System.out.print("Enter k: ");
            int k = sc.nextInt();

            String result = kthDistinct(arr, k);

            System.out.println("Output: " + result);

            sc.close();
        }
    }

}
