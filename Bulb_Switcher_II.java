// LeetCode 672. Bulb Switcher II
// Complexity
// Time: O(1)
// Space: O(1)

import java.util.HashSet;
import java.util.Set;

public class Bulb_Switcher_II {
    public static int flipLights(int n, int presses) {

        int m = Math.min(n, 6);
        Set<String> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses ||
                    count % 2 != presses % 2) {
                continue;
            }

            int[] bulbs = new int[m];

            for (int i = 0; i < m; i++) {
                bulbs[i] = 1;
            }

            if ((mask & 1) != 0) {
                for (int i = 0; i < m; i++) {
                    bulbs[i] ^= 1;
                }
            }

            if ((mask & 2) != 0) {
                for (int i = 1; i < m; i += 2) {
                    bulbs[i] ^= 1;
                }
            }

            if ((mask & 4) != 0) {
                for (int i = 0; i < m; i += 2) {
                    bulbs[i] ^= 1;
                }
            }

            if ((mask & 8) != 0) {
                for (int i = 0; i < m; i += 3) {
                    bulbs[i] ^= 1;
                }
            }

            states.add(java.util.Arrays.toString(bulbs));
        }

        return states.size();
    }

    public static void main(String[] args) {
        int n = 1;
        int presses = 1;
        System.out.println(flipLights(n, presses));
    }
}
