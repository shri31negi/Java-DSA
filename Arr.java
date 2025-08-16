import java.util.*;

public class Arr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int[] minMax = findMinMax(arr, n);
        System.out.println("Minimum value: " + minMax[0]);
        System.out.println("Maximum value: " + minMax[1]);

        reverseArray(n,arr);
    }

    public static int[] findMinMax(int[] arr, int n) {
        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return new int[]{min, max};
    }

    public static void reverseArray(int n, int[] arr) {
        System.out.print("Reversed array: ");
        int i  =0 , j = arr.length-1;

        while(i<j){ 
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;    
        }
        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k]+ " ");

        }
    }
}
