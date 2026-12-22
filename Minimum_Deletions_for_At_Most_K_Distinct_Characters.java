// LeetCode 3545. Minimum Deletions for At Most K Distinct Characters
// Complexity
// Time: O(n)
// Space: O(1)

import java.util.Arrays;

public class Minimum_Deletions_for_At_Most_K_Distinct_Characters {
    public static int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int ans = 0;

        for (int i = 0; i < 26 - k; i++) {
            ans += freq[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(minDeletion(s, k));
    }
}
