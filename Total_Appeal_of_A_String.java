// LeetCode 2262. Total Appeal of A String
// Complexity
// Time: O(n)
// Space: O(1)

import java.util.Arrays;

public class Total_Appeal_of_A_String {
    public static long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        long current = 0;
        long ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int c = s.charAt(i) - 'a';

            current += i - last[c];

            ans += current;

            last[c] = i;
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "abbca";
        System.out.println(appealSum(s));
    }
}
