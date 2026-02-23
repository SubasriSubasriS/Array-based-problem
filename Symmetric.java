import java.util.*;
public class Symmetric {
    public static void main(String[] args){
        int arr[][]={ {1,2},{3,4},{2,1},{4,3}};
        HashMap<Integer,Integer> hm=new HashMap<>();
        for( int i=0;i<arr.length;i++)
        {
            int a=arr[i][0];
            int b=arr[i][1];
            if(hm.containsKey(b) && hm.get(b)==a)
            {
                System.out.println(a+" "+b);
            }
            else
            {
                hm.put(a,b);
            }


        }
    }

    
}
