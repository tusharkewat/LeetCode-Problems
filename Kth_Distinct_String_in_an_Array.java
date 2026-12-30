// LeetCode 2053. Kth Distinct String in an Array
// Complexity
// Time: O(n)
// Space: O(n)

import java.util.HashMap;

public class Kth_Distinct_String_in_an_Array {
    public static String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {

            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }

    public static void main(String[] args) {
        String[] arr = new String[] { "d", "b", "c", "b", "c", "a" };
        int k = 2;
        System.out.println(kthDistinct(arr, k));
    }
}
