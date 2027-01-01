// LeetCode 278. First Bad Version
// Complexity
// Time: O(log n)
// Space: O(1)

public class First_Bad_Version {

    static int firstBad = 4;

    static boolean isBadVersion(int version) {
        return version >= firstBad;
    }

    public static int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(firstBadVersion(n));
    }
}
