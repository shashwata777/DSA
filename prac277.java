
import java.util.*;

public class prac277 {

    public class Main {

        public static int flipLights(int n, int presses) {

            n = Math.min(n, 6);

            Set<Integer> states = new HashSet<>();
            states.add((1 << n) - 1);

            int all = (1 << n) - 1;
            int even = 0;
            int odd = 0;
            int special = 0;

            for (int i = 1; i <= n; i++) {

                if (i % 2 == 0) {
                    even |= (1 << (i - 1));
                } else {
                    odd |= (1 << (i - 1));
                }

                if ((i - 1) % 3 == 0) {
                    special |= (1 << (i - 1));
                }
            }

            for (int p = 0; p < presses; p++) {

                Set<Integer> next = new HashSet<>();

                for (int state : states) {

                    // Button 1: Flip all bulbs
                    next.add(state ^ all);

                    // Button 2: Flip even bulbs
                    next.add(state ^ even);

                    // Button 3: Flip odd bulbs
                    next.add(state ^ odd);

                    // Button 4: Flip bulbs 1, 4, 7...
                    next.add(state ^ special);
                }

                states = next;
            }

            return states.size();
        }

        public static void main(String[] args) {

            System.out.println(flipLights(1, 1)); // Output: 2
            System.out.println(flipLights(2, 1)); // Output: 3
            System.out.println(flipLights(3, 1)); // Output: 4

            System.out.println(flipLights(3, 2));
            System.out.println(flipLights(1000, 1000));
        }
    }

}
