public class Insertion_sort{
    public static void main(String[] args) {
        int[] arr = {6,3,4,5,7,1,9,10,3};

        for(int i=0; i<arr.length; i++){
            int n = arr[i];
            int j =i-1;
            while(j>=0 && arr[j]> n){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = n;
        }
    }
}