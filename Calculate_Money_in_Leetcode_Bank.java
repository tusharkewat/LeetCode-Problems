// LeetCode 1716. Calculate Money in Leetcode Bank
// Complexity
// Time: O(n)
// Space: O(1)

public class Calculate_Money_in_Leetcode_Bank {
    public static int totalMoney(int n) {
        int total = 0;
        int monday = 1;
        int money = 1;

        for (int day = 1; day <= n; day++) {
            total += money;
            money++;

            if (day % 7 == 0) {
                monday++;
                money = monday;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(totalMoney(n));
    }
}
