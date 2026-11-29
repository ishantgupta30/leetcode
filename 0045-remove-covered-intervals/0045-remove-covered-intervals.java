
import java.util.*;

class Solution {
    public int removeCoveredIntervals(int[][] intervals) {

        // Sort by start ascending.
        // If start is equal, sort by end descending.
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1];
            }
            return a[0] - b[0];
        });

        int count = 0;
        int maxEnd = -1;

        for (int[] interval : intervals) {

            int start = interval[0];
            int end = interval[1];

            // Current interval is covered
            if (end <= maxEnd) {
                continue;
            }

            // Current interval is not covered
            count++;
            maxEnd = end;
        }

        return count;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna