import java.util.Scanner;

public class ZeroOneKnapsack {

    public static int solve(int W, int[] wt, int[] val, int n) {
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        val[i - 1] + dp[i - 1][w - wt[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][W];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = scanner.nextInt();

        int[] val = new int[n];
        int[] wt = new int[n];

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            val[i] = scanner.nextInt();
            wt[i] = scanner.nextInt();
        }

        System.out.print("Enter capacity of knapsack: ");
        int W = scanner.nextInt();

        System.out.println("Maximum value in 0-1 Knapsack = " + solve(W, wt, val, n));

        scanner.close();
    }
}
