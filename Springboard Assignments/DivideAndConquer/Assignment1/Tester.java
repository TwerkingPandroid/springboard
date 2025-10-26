package DivideAndConquer.Assignment1;

class Tester {

    public static int findMaxSum(int arr[], int low, int high) {
        // Base case: If there is only one element
        if (low == high) {
            return arr[low];
        }

        // Find the middle point
        int mid = (low + high) / 2;

        // Return the maximum of the following three:
        // a) Maximum subarray sum in the left subarray
        int maxLeftSum = findMaxSum(arr, low, mid);
        // b) Maximum subarray sum in the right subarray
        int maxRightSum = findMaxSum(arr, mid + 1, high);
        // c) Maximum subarray sum such that the subarray crosses the midpoint
        int maxCrossingSum = findMaxCrossingSubarraySum(arr, low, mid, high);

        return Math.max(Math.max(maxLeftSum, maxRightSum), maxCrossingSum);
    }

    public static int findMaxCrossingSubarraySum(int arr[], int low, int mid, int high) {
        // Find the maximum sum of a subarray in the left half ending at mid
        int leftSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = mid; i >= low; i--) {
            sum = sum + arr[i];
            if (sum > leftSum) {
                leftSum = sum;
            }
        }

        // Find the maximum sum of a subarray in the right half starting from mid+1
        int rightSum = Integer.MIN_VALUE;
        sum = 0;
        for (int i = mid + 1; i <= high; i++) {
            sum = sum + arr[i];
            if (sum > rightSum) {
                rightSum = sum;
            }
        }

        // Return the sum of the maximums of the left and right halves
        return leftSum + rightSum;
    }

    public static void main(String[] args) {
        int arr[] = { -2, -5, 6, -2, -3, 1, 5, -6 };
        System.out.println("Maximum sum: " + findMaxSum(arr, 0, arr.length - 1));
    }
}
