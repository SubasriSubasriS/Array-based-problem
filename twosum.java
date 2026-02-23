import java.util.*;
public class twosum {
    public static void main(String[] args){
        int arr[]={2,7,11,15};
        int target=9;/* 
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]+arr[j]==target){
                    System.out.println(i+" "+j);
                }
            }*/
        Map<Integer,Integer> hs=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int sum=target-arr[i];
            if(hs.containsKey(sum)){
                System.out.println(hs.get(sum)+" "+i);
            }
            hs.put(arr[i],i);
    }
}
}
    

