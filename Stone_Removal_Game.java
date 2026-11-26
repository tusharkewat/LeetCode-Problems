// LeetCode 3360. Stone Removal Game
// Complexity
// Time: O(1)
// Space: O(1)

public class Stone_Removal_Game {
    public static boolean canAliceWin(int n) {
        int remove = 10;
        boolean aliceTurn = true;

        while (n >= remove) {
            n -= remove;
            remove--;

            aliceTurn = !aliceTurn;
        }

        return !aliceTurn;
    }

    public static void main(String[] args) {
        int n = 12;
        System.out.println(canAliceWin(n));
    }
}
