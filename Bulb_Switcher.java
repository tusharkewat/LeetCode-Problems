// LeetCode 319. Bulb Switcher
// Complexity
// Time: O(1)
// Space: O(1)

public class Bulb_Switcher {
   public static int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    } 

    public static void main(String[] args) {
        int n = 3;
        System.out.println(bulbSwitch(n));
    }
}
