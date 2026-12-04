// LeetCode 3884. First Matching Character From Both Ends
// Complexity
// Time: O(n)
// Space: O(1)

public class First_Matching_Character_From_Both_Ends {
    public static int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String s = "abcacbd";
        System.out.println(firstMatchingIndex(s));
    }
}
