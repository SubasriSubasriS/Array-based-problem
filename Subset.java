import java.util.*;
public class Subset {
    public static void main(String args[])
    {
        int arr1[]={1,2,3};
        int arr2[]={1,2,3};
        boolean flag=true;
        HashSet<Integer> s=new HashSet<>();
        for(int i:arr2)
        {
            s.add(i);
        }
        for(int i:arr1)
        {
            if(!s.contains(i))
            {
                flag=false;
                break;
            }
        }
        System.out.println(flag);

    }
    
}
