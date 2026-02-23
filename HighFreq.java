import java.util.*;
public class HighFreq {
    public static void main(String[] args) {
        int arr[]={1,2,2,3,3,3};
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i:arr)
        {
            hm.put(i,hm.getOrDefault(i,0)+1);

        }
        int max=0;
        int ele=0;
        for(int i:hm.keySet())
        {
            if(hm.get(i)>max)
            {
                max=hm.get(i);
                ele=i;
            }

        }
        System.out.println(ele);
    }
    
}
