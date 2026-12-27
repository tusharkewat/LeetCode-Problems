// LeetCode 3894. Traffic Signal Color
// Complexity
// Time: O(1)
// Space: O(1)

public class Traffic_Signal_Color {
    public static String trafficSignal(int timer) {

        if (timer == 0) {
            return "Green";
        }
        else if (timer == 30) {
            return "Orange";
        }
        else if (timer > 30 && timer <= 90) {
            return "Red";
        }
        else {
            return "Invalid";
        }
    }

    public static void main(String[] args) {
        int timer = 60;
        System.out.println(trafficSignal(timer));
    }
}
