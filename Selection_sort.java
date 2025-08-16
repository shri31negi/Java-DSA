public class Selection_sort {

    public static void main(String[] args) {
        int[] a = {7, 8, 0, 3, 4, 6, 9, 1};
        int n = a.length;
        selec_sort(a, n);
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
    public static void selec_sort(int[] a, int n) {
        for (int i = 0; i < n - 1; i++) {
            int small = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[small]) {
                    small = j;
                }
            }
            int temp = a[i];
            a[i] = a[small];
            a[small] = temp;
        }
    }
}
