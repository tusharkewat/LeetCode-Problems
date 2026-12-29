// LeetCode 89. Gray Code
// Complexity
// Time: O(2^n)
// Space: O(2^n)

import java.util.ArrayList;
import java.util.List;

public class Gray_Code {
    public static List<Integer> grayCode(int n) {

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < (1 << n); i++) {

            int gray = i ^ (i >> 1);

            ans.add(gray);
        }

        return ans;
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(grayCode(n));
    }
}
