import java.util.*;
public class Duplicate{
    public static void main(String args[]){
        int n=5;
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int j=1;
        for(int i=1;i<n;i++)
        {
            if(arr[i]!=arr[i-1])
            {
                arr[j++]=arr[i];
            }
        }
        for(int i=0;i<j;i++)
        {
            System.out.println(arr[i]);
        }
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            hs.add(arr[i]);
        }
        System.out.println(hs);
    } 
}
 
