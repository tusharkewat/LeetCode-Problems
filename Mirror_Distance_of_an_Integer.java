// LeetCode 3783. Mirror Distance of an Integer
// Complexity
// Time: O(log n)
// Space: O(1)

public class Mirror_Distance_of_an_Integer {
    public static int mirrorDistance(int n) {

        int original = n;
        int reverse = 0;

        while (n > 0) {
            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        return Math.abs(original - reverse);
    }

    public static void main(String[] args) {
        int n = 25;
        System.out.println(mirrorDistance(n));
    }
}
