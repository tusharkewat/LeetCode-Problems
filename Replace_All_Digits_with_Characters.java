// LeetCode 1844. Replace All Digits with Characters
// Complexity
// Time: O(n)
// Space: O(n)

public class Replace_All_Digits_with_Characters {
    public static String replaceDigits(String s) {

        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {

            int digit = arr[i] - '0';

            arr[i] = (char) (arr[i - 1] + digit);
        }

        return new String(arr);
    }

    public static void main(String[] args) {
        String s = "a1c1e1";
        System.out.println(replaceDigits(s));
    }
}
