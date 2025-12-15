import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.StringTokenizer;

public class AlgoritmisForOlimp {
    static StreamTokenizer streamTokenizer;

    public static void main(String[] args) throws IOException {
        streamTokenizer = new StreamTokenizer(new FileReader("input.txt"));
        int n = nextInt();
        int[] wts = new int[n];
        int[] costs = new int[n];

        for (int i = 0; i < n; i++) {
            wts[i] = nextInt();
        }
        for (int i = 0; i < n; i++) {
            costs[i] = nextInt();
        }
        int W = nextInt();

        System.out.println(knapsack(wts, costs, W));
        System.out.println(Arrays.toString(sumOfPairEnumeration(new int[]{2, 3, 4, 5}, 10)));
    }

    public static void bubbleSort(int[] array) {
        boolean sort = false;
        int temp;
        int n = 1;
        while (!sort) {
            sort = true;
            for (int i = 0; i < array.length - n; i++) {
                if (array[i] > array[i + 1]) {
                    temp = array[i];
                    array[i] = array[i + 1];
                    sort = false;
                }
            }
            n++;
        }
    }

    static int knapsack(int[] wts, int[] coast, int W) {
        int[] dp = new int[W + 1];
        dp[0] = 0;
        for (int w = 1; w < W + 1; w++) {
            dp[w] = dp[w - 1];
            for (int i = 0; i < wts.length; i++) {
                if (wts[i] <= w) {
                    dp[w] = Math.max(dp[w], dp[w - wts[i]] + coast[i]);
                }
            }

        }
        return dp[W];
    }

    static int nextInt() throws IOException {
        streamTokenizer.nextToken();
        return (int) streamTokenizer.nval;
    }

    static int[] sumOfPairEnumeration(int[] array, int k) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                if (array[i] + array[j] == k)
                    return new int[]{array[i], array[j]};
            }
        }
        return new int[0];
    }

    static int ino(int[] waist, int[] coast, int W) {
        int n = waist.length;
        int dp[][] = new int[W][n];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= W; j++) {
                if (waist[i - 1] <= W) {
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - waist[j - 1]][j - 1] + coast[j - 1]);

                } else dp[i][j] = dp[i][j - 1];
            }

        }


        return n;
    }
}














