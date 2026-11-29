// LeetCode 1103. Distribute Candies to People
// Complexity
// Time: O( √C )
// Space: O(1)

import java.util.Arrays;

public class Distribute_Candies_to_People {
    public static int[] distributeCandies(int candies, int num_people) {

        int[] ans = new int[num_people];

        int give = 1;
        int i = 0;

        while (candies > 0) {

            int current = Math.min(candies, give);

            ans[i % num_people] += current;

            candies -= current;

            give++;
            i++;
        }

        return ans;
    }

    public static void main(String[] args) {
        int candies = 7;
        int num_people = 4;

        System.out.println(Arrays.toString(distributeCandies(candies, num_people)));
    }
}
