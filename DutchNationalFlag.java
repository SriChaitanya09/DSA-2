public class DutchNationalFlag {

    // Function to sort S, P, F represented as 0, 1, 2
    public static void sortStatuses(int[] arr) {
        int low = 0, mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            switch (arr[mid]) {
                case 0: // SUCCESS (S)
                    swap(arr, low, mid);
                    low++;
                    mid++;
                    break;

                case 1: // PENDING (P)
                    mid++;
                    break;

                case 2: // FAILED (F)
                    swap(arr, mid, high);
                    high--;
                    break;
            }
        }
    }

    // Swap function
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Driver code
    public static void main(String[] args) {
        int[] arr = {2, 0, 1, 2, 0, 0, 1, 2, 1, 0, 2, 1};

        sortStatuses(arr);

        System.out.print("Sorted Statuses: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}