// LeetCode 1025. Divisor Game
// Complexity
// Time: O(1)
// Space: O(1)

public class Divisor_Game {
    public static boolean divisorGame(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(divisorGame(n));
    }
}
