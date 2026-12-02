// LeetCode 2544. Alternating Digit Sum
// Complexity
// Time: O(d)
// Space: O(1)

public class Alternating_Digit_Sum {
    public static int alternateDigitSum(int n) {

        int reverse = 0;

        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }

        int sum = 0;
        int sign = 1;
        
        while (reverse > 0) {
            int digit = reverse % 10;

            sum += digit * sign;

            sign = -sign;

           reverse /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        int n = 1234;
        System.out.println(alternateDigitSum(n));
    }
}
