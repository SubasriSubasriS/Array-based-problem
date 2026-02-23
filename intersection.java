import java.util.*;
public class intersection {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr1[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            arr2[i]=sc.nextInt();
        }
        HashSet<Integer> hs=new HashSet<>();
        ArrayList<Integer> al=new ArrayList<>();
        for(int i:arr1)
        {
            hs.add(i);
        }
        for(int j:arr2)
        {
            if(hs.contains(j))
            {
                al.add(j);
                hs.remove(j);
            }
        }
    System.out.println(al);
    }
    
}
