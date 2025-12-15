import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.util.ArrayList;
import java.util.Scanner;

public class InformatiksKnapsack {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new FileReader("input.txt"));
        int n = scanner.nextInt();
        int[] num = new int[(int) Math.cbrt(n)];
        int[] cf = new int[n];
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) Math.pow(i + 1, 3);
        }
        for (int i = 0; i < cf.length; i++) {
            cf[i] = 1;

        }
        System.out.println(knapsack1(num,  n));
    }

    static int knapsack1(int[] wts,  int W)
    {
        int n = wts.length;
        int[] dp = new int[W + 1];
        for (int i = 0; i < dp.length; i++) {
            dp[i] = i;
        }
        for (int w = 1; w <= W; w++)
        {

            for (int i = 0; i < wts.length; i++)
            {
                if (wts[i] <= w)
                {
                    dp[w] = Math.min(dp[w], dp[w - wts[i]] + 1);
                }
            }
        }
        return dp[W];
    }
}
