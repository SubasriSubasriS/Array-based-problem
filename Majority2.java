import java.util.*;
public class Majority2{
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
           int count1=0;
           int count2=0;
           int ele1=-1;
           int ele2=-1;
           for(int i:arr)
           {
            if(count1==0)
            {
                count1=1;
                ele1=i;
            }
            if(count2==0)
            {
                count2=1;
                ele2=i;
            }
            if(i==ele1)
            {
                count1++;
            }
            else if(i==ele2)
            {
                count2++;
            }
            else
            {

                count1--;
                count2--;
            }
           }
        count1=0;
        count2=0;
           for (int x : arr) {
            if (x == ele1) count1++;
            else if (x == ele2) count2++;
        }

        if (count1 > n / 3) System.out.print(ele1 + " ");
        if (count2 > n / 3) System.out.print(ele2 + " ");
           
            
    }
}
