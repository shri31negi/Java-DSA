public class Bubblesort{
    public static void main(String[] args) {
        int[] a={2,5,7,8,1,4,6};
        int n = a.length;
        bubble(a,  n);
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
    public static void bubble(int[] a, int n){
            for(int i = 0 ; i <n ; i++){
                for(int j = 0 ; j <n-1-i ; j++){
                    if(a[j] > a[j+1]){
                        int t = a[j];
                        a[j] = a[j+1];
                        a[j+1] = t;
                    } else{ 
                        break; 
                    }
            }
    }
    }
}
