import java.util.*;
public class prac250 {




    public class Main {

        public static int maximumSaleItems(int[][] items, int budget) {

            int n = items.length;
            int maxFactor = 0;
            int minPrice = Integer.MAX_VALUE;

            int[] freq = new int[n + 1];

            for (int[] item : items) {
                freq[item[0]]++;
                maxFactor = Math.max(maxFactor, item[0]);
                minPrice = Math.min(minPrice, item[1]);
            }

            int[] multiples = new int[maxFactor + 1];

            for (int i = 1; i <= maxFactor; i++) {
                for (int j = i; j <= maxFactor; j += i) {
                    multiples[i] += freq[j];
                }
            }

            TreeMap<Integer, Long> bonus = new TreeMap<>();

            for (int[] item : items) {
                int factor = item[0];
                int price = item[1];

                int freeCount = multiples[factor] - 1;

                if (freeCount > 0 && price < 2L * minPrice) {
                    bonus.put(
                            price,
                            bonus.getOrDefault(price, 0L) + freeCount
                    );
                }
            }

            long remaining = budget;
            long answer = 0;

            for (Map.Entry<Integer, Long> entry : bonus.entrySet()) {

                int price = entry.getKey();
                long available = entry.getValue();

                long take = Math.min(available, remaining / price);

                answer += take * 2;
                remaining -= take * price;
            }

            answer += remaining / minPrice;

            return (int) answer;
        }

        public static void main(String[] args) {

            int[][] items = {
                    {1, 6},
                    {2, 4},
                    {3, 5}
            };

            int budget = 19;

            System.out.println(maximumSaleItems(items, budget));
        }
    }

}
