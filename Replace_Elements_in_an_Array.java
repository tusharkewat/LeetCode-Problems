// LeetCode 2295. Replace Elements in an Array
// Complexity
// Time: O(n + m)
// Space: O(n)

import java.util.Arrays;
import java.util.HashMap;

public class Replace_Elements_in_an_Array {
    public static int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 4, 6 };
        int[][] operations = new int[][] { { 1, 3 }, { 4, 7 }, { 6, 1 } };

        System.out.println(Arrays.toString(arrayChange(nums, operations)));
    }
}
