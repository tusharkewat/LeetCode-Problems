// LeetCode 2256. Minimum Average Difference
// Complexity
// Time: O(n)
// Space: O(1)

public class Minimum_Average_Difference {
    public static int minimumAverageDifference(int[] nums) {

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = rightSum / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 3, 9, 5, 3};
        System.out.println(minimumAverageDifference(nums));
    }
}
