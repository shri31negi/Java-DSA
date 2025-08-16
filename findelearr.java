public class findelearr{
    public static void main(String[] args){
        int [] arr = {1,4,6,7,2,8,1,6};
        int item = 1; 
        System.out.println(find(arr,item, 0));
    }
    public static int find(int[]arr , int ele,int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==ele){
            return i;
        }
        int ans = find(arr,ele,i+1);

        return ans;
    }
}