import java.util.*;
public class Majority{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }/* 
        int len=arr.length/2;
        for(int i=0;i<n;i++)
        {
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[i]==arr[j])
                {
                    count++;
                }
        }
        if(count>len)
        {
            System.out.println(arr[i]);
            break;
        }
            */
           int count=0;
           int ele=0;
           for(int i:arr)
           {
            if(count==0)
            {
                count=1;
                ele=i;
            }
            if(i==ele)
            {
                count++;
            }
            else
            {
                count--;
            }
           }
           System.out.println(ele);
            
    }
}
