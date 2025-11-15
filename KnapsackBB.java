import java.util.*;

class Node {
    int level, profit, weight;
    double bound;
}

public class KnapsackBB {

    static double bound(Node u, int n, int W, int[] wt, int[] val) {
        if (u.weight >= W) return 0;

        double profitBound = u.profit;
        int j = u.level + 1;
        int totWeight = u.weight;

        while (j < n && totWeight + wt[j] <= W) {
            totWeight += wt[j];
            profitBound += val[j];
            j++;
        }

        if (j < n)
            profitBound += (W - totWeight) * ((double) val[j] / wt[j]);

        return profitBound;
    }

    public static int knapsack(int W, int[] wt, int[] val, int n) {

        Queue<Node> Q = new LinkedList<>();
        Node u = new Node();
        Node v = new Node();
        v.level = -1;
        v.profit = v.weight = 0;

        Q.offer(v);

        int maxProfit = 0;

        while (!Q.isEmpty()) {
            v = Q.poll();

            if (v.level == n - 1)
                continue;

            u.level = v.level + 1;
            u.weight = v.weight + wt[u.level];
            u.profit = v.profit + val[u.level];

            if (u.weight <= W && u.profit > maxProfit)
                maxProfit = u.profit;

            u.bound = bound(u, n, W, wt, val);

            if (u.bound > maxProfit)
                Q.offer(new Node(){{
                    level = u.level;
                    weight = u.weight;
                    profit = u.profit;
                    bound = u.bound;
                }});

            u.weight = v.weight;
            u.profit = v.profit;
            u.bound = bound(u, n, W, wt, val);

            if (u.bound > maxProfit)
                Q.offer(new Node(){{
                    level = u.level;
                    weight = u.weight;
                    profit = u.profit;
                    bound = u.bound;
                }});
        }
        return maxProfit;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] val = new int[n];
        int[] wt = new int[n];

        System.out.println("Enter values of items:");
        for (int i = 0; i < n; i++)
            val[i] = sc.nextInt();

        System.out.println("Enter weights of items:");
        for (int i = 0; i < n; i++)
            wt[i] = sc.nextInt();

        System.out.print("Enter Knapsack capacity W: ");
        int W = sc.nextInt();

        System.out.println("\nMaximum profit = " + knapsack(W, wt, val, n));

        sc.close();
    }
}
