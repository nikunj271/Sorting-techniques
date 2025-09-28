public class BinarySearchWithBubble {
    public static void main(String[] args) {
        int[] unsortedArray = {4, 2, 8, 1, 7, 5, 10, 9, 3, 6};
        int[] sortedArray = bubbleSort(unsortedArray.clone());

        System.out.print("Sorted Array: ");
        for (int num : sortedArray) {
            System.out.print(num + " ");
        }

        int targetValue = 7;
        int index = binarySearch(sortedArray, targetValue);
        System.out.println("\nBinary Search: Index of " + targetValue + " is " + index);
    }

    public static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                count++;
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Bubble Sort Count: " + count);
        return arr;
    }

    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int count = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            count++;

            if (arr[mid] == target) {
                System.out.println("Binary Search Count: " + count);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search Count: " + count);
        return -1; // Element not found
    }
}

