//maze problem with recusion
public class Solution{
    public static void main(String[] args){
        int n = 6;
        maze(n,0,"");
     
                                                                                                                                                                                                                                                                                                     
    }
    public static void maze(int end,int cur, String ans){
        if(cur ==end){
            System.out.println(ans);
            return ;
        }
        if(cur > end){
            return ;
        }
       // maze(end,cur+1,ans+1);
       //maze(end,cur+2,ans+2);
       //maze(end,cur+3,ans+3);
        for(int i=1; i<=6;i++){
            maze(end,cur+i,ans+i);
        }
    }
}
