import java.util.*;

public class trans90 {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[][]=new int[n][n];
        
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
     int res[][]=new int[n][n];
     for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                res[i][j]=arr[j][i];
            }
        }
        for(int i=0;i<n;i++)
        {
            int s=0;
            int e=n-1;
            while(s<e)
            {
                int temp=res[i][s];
                res[i][s]=res[i][e];
                res[i][e ]=temp;
                s++;
                e--;
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
}