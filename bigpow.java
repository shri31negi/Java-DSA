public class bigpow{
    public static void main(String[] args){
        int n = 3;
        int x = 2;
        System.out.println(pow(x,n));
    }
    public static int pow(int x , int n){
        if(n==0){
            return 1;  
        }
        int sp = pow(x ,n-1);
        int self = x*sp;
        return self;
        

    }
}