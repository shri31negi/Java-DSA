public class Merge_sort {
    public static void main(String[] args) {
        int[] arr = {23, 5, 67, 9, 0, 2, 4, 7};
        divide(arr, 0, arr.length - 1);
        print(arr);
    }

    public static void divide(int[] arr, int lo, int hi) {
        if (lo >= hi) return; 

        int mid = (lo + hi) / 2;
        divide(arr, lo, mid);
        divide(arr, mid + 1, hi);
        merge(arr, lo, mid, hi);
    }

    public static void merge(int[] arr, int lo, int mid, int hi) {
        int[] ans = new int[hi - lo + 1];
        int i = lo;
        int j = mid + 1;
        int k = 0; 

        while (i <= mid && j <= hi) {
            if (arr[i] < arr[j]) {
                ans[k] = arr[i];
                i++;
            } else {
                ans[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            ans[k] = arr[i];
            i++;
            k++;
        }

        while (j <= hi) {
            ans[k] = arr[j];
            j++;
            k++;
        }
       for (int p = 0; p < ans.length; p++) {
            arr[lo] = ans[p];
            lo++;
    }
    }
    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
            System.out.println();
    }
    }
}

