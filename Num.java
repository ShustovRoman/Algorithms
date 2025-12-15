import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Num {
    public static void main(String[] args) {

        Number a = new Number(45, new int[]{3,15,5,7});
        System.out.println(a.str);

    }
    static class Number {
        int n;
        int [] array;
        String str = Arrays.toString(array);

        public Number( int n, int[] array) {
            this.array = array;
            this.n = n;
        }
        private static int unfi(int n) {
            int counter = 0;
            for (int i = 1; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    counter+=2;
                }
            }
            if (Math.sqrt(n)%1 == 0)
                counter++;
            return counter;
        }
    }
    void run() {
        Scanner scanner = new Scanner(System.in);
    }

}