import java.util.*;

public class Secon_arr{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        
        int[] arr = new int[n];
        int max1 = arr[0];
        int max2 = arr[1];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        for (int i = 1; i < n; i++) {
            if (arr[i] > max1) {
                max1 = arr[i];
            
        if(arr[i]>max1){
             max2 = max1;
            max1 = arr[i];
        }
        else if(arr[i]<max2){
            max2 = arr[i];
    }
        }
        }
        System.out.println(max2);

    }
}  