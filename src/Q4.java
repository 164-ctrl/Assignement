public class Q4 {

    public static void main(String[] args) {

        String s1 = "MUNEEBMUSHTAQ";   // Your name (spaces removed, uppercase)
        String s2 = "ETAOINSHR";

        int m = s1.length();
        int n = s2.length();

        // Build DP table
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }

        // Backtrack to find the actual LCS string
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }
        lcs.reverse();

        // Print DP Table
        System.out.println("=== DP Table ===");
        System.out.print("      ");
        for (int k = 0; k < n; k++)
            System.out.printf("  %c", s2.charAt(k));
        System.out.println();

        for (int r = 0; r <= m; r++) {
            if (r == 0) System.out.print("    ");
            else        System.out.printf("  %c ", s1.charAt(r - 1));
            for (int c = 0; c <= n; c++)
                System.out.printf(" %2d", dp[r][c]);
            System.out.println();
        }

        // Print Result
        System.out.println("\n==============================");
        System.out.println("  Longest Common Subsequence  ");
        System.out.println("==============================");
        System.out.println("  String 1 : " + s1);
        System.out.println("  String 2 : " + s2);
        System.out.println("  LCS      : " + lcs);
        System.out.println("  Length   : " + dp[m][n]);
        System.out.println("==============================");
    }
}