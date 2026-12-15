// LeetCode 1523. Count Odd Numbers in an Interval Range
// Complexity
// Time: O(1)
// Space: O(1)

public class Count_Odd_Numbers_in_an_Interval_Range {
    public static int countOdds(int low, int high) {
        return (high + 1) / 2 - low / 2;
    }

    public static void main(String[] args) {
        int low = 3;
        int high = 7;
        System.out.println(countOdds(low, high));
    }
}
