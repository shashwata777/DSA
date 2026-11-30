
import java.util.HashMap;
public class prac252 {

        static class Cashier {

            int n, discount, count;
            HashMap<Integer, Integer> map;

            public Cashier(int n, int discount, int[] products, int[] prices) {
                this.n = n;
                this.discount = discount;
                this.count = 0;

                map = new HashMap<>();

                for (int i = 0; i < products.length; i++) {
                    map.put(products[i], prices[i]);
                }
            }

            public double getBill(int[] product, int[] amount) {

                count++;

                double total = 0;

                for (int i = 0; i < product.length; i++) {
                    total += (double) map.get(product[i]) * amount[i];
                }

                if (count % n == 0) {
                    total = total * (100 - discount) / 100.0;
                }

                return total;
            }
        }

        public static void main(String[] args) {

            Cashier cashier = new Cashier(
                    3, 50,
                    new int[]{1, 2, 3, 4, 5, 6, 7},
                    new int[]{100, 200, 300, 400, 300, 200, 100}
            );

            System.out.println(cashier.getBill(
                    new int[]{1, 2}, new int[]{1, 2}));

            System.out.println(cashier.getBill(
                    new int[]{3, 7}, new int[]{10, 10}));

            System.out.println(cashier.getBill(
                    new int[]{1, 2, 3, 4, 5, 6, 7},
                    new int[]{1, 1, 1, 1, 1, 1, 1}));
        }
    }

