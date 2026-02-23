import java.util.*;
public class movezero {
    public static void main(String args[]){
        int n=7;
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }/* 
        int j=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]!=0)
            {
                arr[j++]=arr[i];

            }
        }
        while(j<n)
        {
            arr[j++]=0;
        }
        */
       int j=0;
       for(int i=0;i<n;i++)
       {
        if(arr[i]!=0)
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            j++;
        }
       }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    
}
