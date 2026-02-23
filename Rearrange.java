 import java.util.*;
public class Rearrange {
   
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
    
        int pos=0;
        int neg=1;
        int temp[]=new int[n];
        for(int i=0;i<n;i++)
        {
            if(arr[i]>=0)
            {
                temp[pos]=arr[i];
                pos+=2;
            }
            else
            {
                temp[neg]=arr[i];
                neg+=2;
            }
        }
        for(int i:temp)
        {
            System.out.print(i+" ");
        }
    }
    
}
