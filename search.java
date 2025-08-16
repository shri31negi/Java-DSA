public class search{
    public static void main(String[] args){
        int[] arr = {45,51,67,78,91,81};
        int tar = 45;
        System.out.println(binary_searching(arr, tar));
        System.out.println(linear_search(arr,tar));
        
        
    }
    public static int binary_searching(int[] arr,int tar){
        int lo = 0;
        int hi = arr.length-1;
        while(lo<=hi){
            int mid =(lo+hi)/2;
            if(arr[mid]==tar){
                return mid;
            }else if(arr[mid]>tar){
                hi=mid-1;
            }else{
                lo=mid+1;
            }
        }
        return -1;
    }
    public static int linear_search(int[] arr,int tar){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==tar){
                return i;
            }
        }
        return -1;
    }
}