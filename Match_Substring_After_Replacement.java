// LeetCode 2301. Match Substring After Replacement
// Complexity
// Time: O(128² + k + (n-m+1) × m)
// Space: O(128²)

public class Match_Substring_After_Replacement {
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }

        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                if (!canReplace[original][target]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][] { { 'e', '3' }, { 't', '7' }, { 't', '8' } };

        System.out.println(matchReplacement(s, sub, mappings));
    }
}
