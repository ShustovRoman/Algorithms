import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class Itm {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("input.txt"));
        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        int s = scanner.nextInt();

    }
    static int knapsackITM(int[] wts, int[] cost, int W) {
        int n = wts.length;
        int[] dp = new int[W + 1];
        dp[0] = 0;
        for (int w = 1; w <= W; w++)
        {
            dp[w] = dp[w-1];
            for (int i = 0; i < wts.length; i++)
            {
                if (wts[i] <= w)
                {
                    dp[w] = Math.min(dp[w], dp[w - wts[i]] + cost[i]);
                }
            }
        }
        return dp[W];
    }
}
