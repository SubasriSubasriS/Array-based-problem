import java.util.*;
public class CountDuplicate {
    public static void main(String args[])
    {
        int arr[]={1,2,2,3,4,4,4};
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i=0;i<arr.length;i++)
        {
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++)
        {
            if(hm.get(arr[i])>1)
            {
                System.out.println(arr[i]+" "+hm.get(arr[i]));
            }
        }
    }
    
}
