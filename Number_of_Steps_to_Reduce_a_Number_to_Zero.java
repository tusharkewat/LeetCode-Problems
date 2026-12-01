// LeetCode 1342. Number of Steps to Reduce a Number to Zero
// Complexity
// Time: O(log n)
// Space: O(1)

public class Number_of_Steps_to_Reduce_a_Number_to_Zero {
    public static int numberOfSteps(int num) {

        int steps = 0;

        while (num > 0) {

            if (num % 2 == 0) {
                num = num / 2;
            } else {
                num = num - 1;
            }

            steps++;
        }

        return steps;
    }

    public static void main(String[] args) {
        int num = 14;
        System.out.println(numberOfSteps(num));
    }
}
