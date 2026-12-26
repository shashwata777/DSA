
import java.util.*;
public class prac278 {



    public class Main {

        public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {

            boolean[] on = new boolean[101];

            for (int bulb : bulbs) {
                on[bulb] = !on[bulb];
            }

            List<Integer> result = new ArrayList<>();

            for (int i = 1; i <= 100; i++) {
                if (on[i]) {
                    result.add(i);
                }
            }

            return result;
        }

        public static void main(String[] args) {

            List<Integer> bulbs = Arrays.asList(10, 30, 20, 10);

            List<Integer> result = toggleLightBulbs(bulbs);

            System.out.println(result);
        }
    }

}
