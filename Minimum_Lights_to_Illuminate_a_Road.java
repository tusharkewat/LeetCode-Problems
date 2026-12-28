// LeetCode 3964. Minimum Lights to Illuminate a Road
// Complexity
// Time: O(n)
// Space: O(n)

public class Minimum_Lights_to_Illuminate_a_Road {
   public static int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Step 2: Find dark segments
        int coverage = 0;
        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            if (coverage == 0) {
                count++;
            } else {
                ans += (count + 2) / 3;
                count = 0;
            }
        }

        // Handle the last dark segment
        ans += (count + 2) / 3;

        return ans;
    } 

    public static void main(String[] args) {
        int[] lights = new int[]{0, 0, 0, 0};
        System.out.println(minLights(lights));
    }
}
