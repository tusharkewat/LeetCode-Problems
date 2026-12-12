// LeetCode 3732. Maximum Product of Three Elements After One Replacement
// Complexity
// Time: O(n)
// Space: O(1)

public class Maximum_Product_of_Three_Elements_After_One_Replacement {
    public static long maxProduct(int[] nums) {
        
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {

            long val = Math.abs((long) num);

            if (val > max1) {
                max2 = max1;
                max1 = val;
            }
            else if (val > max2) {
                max2 = val;
            }
        }

        return max1 * max2 * 100000;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{-5, 7, 0};
        System.out.println(maxProduct(nums));
    }
}
