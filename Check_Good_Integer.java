// LeetCode 3959. Check Good Integer\
// Complexity
// Time: O(d)
// Space: O(1)

public class Check_Good_Integer {
    public static boolean checkGoodInteger(int n) {
        
        int sum = 0;
        int squareSum = 0;

        while (n > 0) {

            int digit = n % 10;

            sum += digit;

            squareSum += digit * digit;

            n /= 10;
        }

        if (squareSum - sum >= 50) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int n = 19;
        System.out.println(checkGoodInteger(n));
    }
}
