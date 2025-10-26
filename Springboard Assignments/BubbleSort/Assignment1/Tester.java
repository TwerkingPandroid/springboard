package BubbleSort.Assignment1;

class Tester {

    public static void sortArray(int arr[]) {
        int n = arr.length;
        // Outer loop for passes
        for (int i = 0; i < n - 1; i++) {
            // Inner loop for comparisons and swaps
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j+1] and arr[j]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static int findMaxSum(int arr[], int m) {
        // If the array has fewer than 'm' elements, return 0
        if (arr.length < m) {
            return 0;
        }
        int maxSum = 0;
        // Sum the last 'm' elements (the largest ones)
        for (int i = arr.length - 1; i >= arr.length - m; i--) {
            maxSum += arr[i];
        }
        return maxSum;
    }

    public static int findMinSum(int arr[], int m) {
        // If the array has fewer than 'm' elements, return 0
        if (arr.length < m) {
            return 0;
        }
        int minSum = 0;
        // Sum the first 'm' elements (the smallest ones)
        for (int i = 0; i < m; i++) {
            minSum += arr[i];
        }
        return minSum;
    }

    public static void main(String[] args) {
        int arr[] = { 64, 34, 25, 12, 22, 11, 90 };
        sortArray(arr);
        System.out.println("Maximum Sum for m=4: " + findMaxSum(arr, 4));
        System.out.println("Minimum Sum for m=3: " + findMinSum(arr, 3));
    }

}

