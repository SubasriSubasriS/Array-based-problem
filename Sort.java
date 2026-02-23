import java.util.*;
public class Sort {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new  int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int l=0,m=0,h=arr.length-1;
        while(m<=h)
        {
            if(arr[m]==0)
            {
                int temp=arr[l];
                arr[l]=arr[m];
                arr[m]=temp;
                l++;
                m++;

            }
            else if(arr[m]==1)
            {
                m++;
            }
            else
            {
                int temp=arr[m];
                arr[m]=arr[h];
                arr[h]=temp;
                h--;

            }
            }
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i]+" ");
        }
    }
}