// LeetCode 1837. Sum of Digits in Base K
// Complexity
// Time: O(log n  base k)
// Space: O(1)

public class Sum_of_Digits_in_Base_K {
    public static int sumBase(int n, int k) {

        int sum = 0;

        while (n > 0) {
            int digit = n % k;

            sum += digit;

            n = n / k;
        }

        return sum;
    }

    public static void main(String[] args) {
        int n = 34;
        int k = 6;
        System.out.println(sumBase(n, k));
    }
}
