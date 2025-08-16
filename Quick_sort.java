public class Quick_sort {
    public static void main(String[] args) {
        int[] arr = {23, 5, 78, 3, 4, 7, 8, 11};
        System.out.println("Original array:");
        print(arr);
        
        quick(arr, 0, arr.length - 1);
        
        System.out.println("Sorted array:");
        print(arr);
    }

    public static void quick(int[] arr, int lo, int hi) {
        if (lo < hi) {
            int pivotIndex = part(arr, lo, hi);
            quick(arr, lo, pivotIndex - 1);
            quick(arr, pivotIndex + 1, hi);
        }
    }

    public static int part(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int idx = lo; // Start idx at lo
        for (int i = lo; i < hi; i++) {
            if (arr[i] <= pivot) {
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
                idx++;
            }
        }
        int temp = arr[hi];
        arr[hi] = arr[idx];
        arr[idx] = temp;
        return idx;
    }

    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
