class Binary{
    public static void main(String[] args) {
   int[] arr = {2,4,5,7,9,11,21,54,55,78};
   int tar = 5;
   System.out.println(binary_search(arr,tar));
}

public static int binary_search(int[] arr, int tar){
    int lo=0;
    int hi=arr.length-1;
    while(lo<hi){
        int mid = lo+(hi-lo)/2;

        if(arr[mid]==tar){
            return mid;
            }
        else if(arr[mid] <tar){
            lo = mid+1;
        }    
        else{
            hi = mid +1;
        }
       } return -1;
   }
}