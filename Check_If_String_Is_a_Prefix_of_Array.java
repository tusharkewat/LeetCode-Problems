// LeetCode 1961. Check If String Is a Prefix of Array
// Complexity
// Time: O(n)
// Space: O(1)

public class Check_If_String_Is_a_Prefix_of_Array {
    public static boolean isPrefixString(String s, String[] words) {

        int index = 0;

        for (String word : words) {

            if (!s.startsWith(word, index)) {
                return false;
            }

            index += word.length();

            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[] { "i", "love", "leetcode", "apples" };
        System.out.println(isPrefixString(s, words));
    }
}
