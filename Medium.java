import java.util.Scanner;

public class Medium {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        
         int d=sc.nextInt();
          int k=sc.nextInt();
        for(int i=0;i<n;i++)

        {
            arr[i]=sc.nextInt();
        }

        int f=arr[0];
        for(int i=1;i<n;i++)
        {
            arr[i-1]=arr[i];
        }
        
        arr[n-1]=f;
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        int temp[]=new int[n];
        int j=0;
        for(int i=d;i<n;i++)
        {
            temp[j++]=arr[i];
        }
        for(int i=0;i<d;i++)
        {
            temp[j++]=arr[i];
        }
         for(int i=0;i<n;i++)
        {
            System.out.println(temp[i]+" ");

        }
        
         k=k%n;
        rev(arr,0,k-1);
        rev(arr,k,n-1);
        rev(arr,0,n-1);
         for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]+" ");

        }
    }
    public static void rev(int []arr,int start,int end)
    {
       
        while(start<end)
        {
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
