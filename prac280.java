public class prac280 {


    public class Main {

        public static int minLights(int[] lights) {
            int n = lights.length;

            int[] diff = new int[n + 1];

            // Step 1: Mark existing bulb coverage
            for (int i = 0; i < n; i++) {
                if (lights[i] > 0) {
                    int left = Math.max(0, i - lights[i]);
                    int right = Math.min(n - 1, i + lights[i]);

                    diff[left]++;
                    diff[right + 1]--;
                }
            }

            // Step 2: Greedily install additional bulbs
            int ans = 0;
            int coverage = 0;

            for (int i = 0; i < n; i++) {
                coverage += diff[i];

                if (coverage == 0) {
                    ans++;

                    int bulbPosition = Math.min(i + 1, n - 1);

                    int left = Math.max(0, bulbPosition - 1);
                    int right = Math.min(n - 1, bulbPosition + 1);

                    diff[left]++;
                    diff[right + 1]--;

                    coverage++;
                }
            }

            return ans;
        }

        public static void main(String[] args) {

            int[] lights1 = {0, 0, 0, 0};
            System.out.println(minLights(lights1)); // Output: 2

            int[] lights2 = {0, 0, 0, 2, 0};
            System.out.println(minLights(lights2)); // Output: 1
        }
    }

}
