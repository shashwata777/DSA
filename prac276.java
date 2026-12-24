

import java.util.Scanner;
public class prac276 {



    public class Main {

        public static int bulbSwitch(int n) {
            return (int) Math.sqrt(n);
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter n: ");
            int n = sc.nextInt();

            int result = bulbSwitch(n);

            System.out.println("Number of bulbs ON: " + result);

            sc.close();
        }
    }

}
