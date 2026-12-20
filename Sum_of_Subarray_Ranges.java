// LeetCode 2104. Sum of Subarray Ranges
// Complexity
// Time: O(n²)
// Space: O(1)

public class Sum_of_Subarray_Ranges {
    public static long subArrayRanges(int[] nums) {

        long sum = 0;

        for (int i = 0; i < nums.length; i++) {

            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < nums.length; j++) {

                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += (long) max - min;
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        System.out.println(subArrayRanges(nums));
    }
}
