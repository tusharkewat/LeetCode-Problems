// LeetCode 1295. Find Numbers with Even Number of Digits
// Complexity
// Time: O(n * d)
// Space: O(1)

public class Find_Numbers_with_Even_Number_of_Digits {
    public static int findNumbers(int[] nums) {
        
        int count = 0;

        for (int num : nums) {

            int digit = 0;

            while (num > 0) {
                digit++;
                num = num / 10;
            }

            if (digit % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{555, 901, 482, 1771};
        System.out.println(findNumbers(nums));
    }
}
