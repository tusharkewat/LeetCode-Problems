// LeetCode 1304. Find N Unique Integers Sum up to Zero
// Complexity
// Time: O(n)
// Space: O(n)

import java.util.Arrays;

public class Find_N_Unique_Integers_Sum_up_to_Zero {
    public static int[] sumZero(int n) {
        int[] ans = new int[n];

        int index = 0;

        for (int i = 1; i <= n / 2; i++) {
            ans[index++] = i;
            ans[index++] = -i;
        }

        if (n % 2 != 0) {
            ans[index] = 0;
        }

        return ans;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(Arrays.toString(sumZero(n)));
    }
}
