import java.util.*;
public class twice {
    public static void main(String args[])
    {
        int arr[]={1,6,4,3,6,3,2,5,1};
        Arrays.sort(arr);
        HashSet<Integer> al=new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {int count=0;
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                }

            }
            if(count==2)
            {
                al.add(arr[i]);
            }
        }
        System.out.println(al);


        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i=0;i<arr.length;i++)
        {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int key : map.keySet()) {
            if(map.get(key)==2)
            System.out.println(key);
        }
        System.out.println(map.keySet());
          System.out.println(map);
            System.out.println(map.get(3));
             for (int key : map.keySet()) {
        
            System.out.println(key+"times:"+map.get(key));
        }
        


    }
}
