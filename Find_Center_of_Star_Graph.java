// LeetCode 1791. Find Center of Star Graph
// Complexity
// Time: O(1)
// Space: O(1)

public class Find_Center_of_Star_Graph {
    public static int findCenter(int[][] edges) {

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }

    public static void main(String[] args) {
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
        System.out.println(findCenter(edges));
    }
}
