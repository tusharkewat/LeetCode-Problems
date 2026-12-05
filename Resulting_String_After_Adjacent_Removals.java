// LeetCode 3561. Resulting String After Adjacent Removals
// Complexity
// Time: O(n)
// Space: O(n)

public class Resulting_String_After_Adjacent_Removals {
    public static String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() > 0 &&
                    (Math.abs(stack.charAt(stack.length() - 1) - ch) == 1 ||
                            Math.abs(stack.charAt(stack.length() - 1) - ch) == 25)) {
                
                stack.deleteCharAt(stack.length() - 1);

            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }

    public static void main(String[] args) {
        String s = "abc";
        System.out.println(resultingString(s));
    }
}
