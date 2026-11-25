// LeetCode 989. Add to Array-Form of Integer
// Complexity
// Time: O(n + log k)
// Space: O(n + log k)

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Add_to_Array_Form_of_Integer {
    public static List<Integer> addToArrayForm(int[] num, int k) {

        List<Integer> ans = new ArrayList<>();

        int i = num.length - 1;

        while (i >= 0 || k > 0) {

            if (i >= 0) {
                k += num[i];
            }

            ans.add(k % 10);

            k /= 10;
            i--;
        }

        Collections.reverse(ans);

        return ans;
    }

    public static void main(String[] args) {
        int[] num = new int[] { 1, 2, 0, 0 };
        int k = 34;

        System.out.println(addToArrayForm(num, k));
    }
}
