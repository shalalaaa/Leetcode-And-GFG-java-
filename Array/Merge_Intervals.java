import java.util.*;

public class Merge_Intervals {
    public static void main(String[] args) {

        int[][] intervals = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 18}
        };

        // Step 1: Sort intervals according to starting value
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Create an ArrayList to store merged intervals
        ArrayList<int[]> result = new ArrayList<>();

        // Step 3: Add the first interval
        result.add(intervals[0]);

        // Step 4: Traverse remaining intervals
        for (int i = 1; i < intervals.length; i++) {

            int[] current = intervals[i];

            int[] previous = result.get(result.size() - 1);

            // Check if intervals overlap
            if (current[0] <= previous[1]) {

                // Merge intervals
                previous[1] = Math.max(previous[1], current[1]);

            } else {

                // No overlap, add current interval
                result.add(current);
            }
        }

        // Step 5: Print the result
        for (int[] interval : result) {
            System.out.println(Arrays.toString(interval));
        }
    }
}

