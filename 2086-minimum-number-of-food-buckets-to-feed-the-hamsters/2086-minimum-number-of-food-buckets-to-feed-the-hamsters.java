
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 'H') {
                continue;
            }

            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Place bucket on the right if possible
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }

            // Otherwise, place bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }

            // No available position
            else {
                return -1;
            }
        }

        return buckets;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna