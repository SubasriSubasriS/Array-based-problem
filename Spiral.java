 import java.util.*;
public class Spiral {   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int arr[][]=new int[n][m];
        

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
     ArrayList<Integer> res=new ArrayList<>();
     int top=0;
     int bottom=n-1;
     int left=0;
        int right=m-1;
        while(top<=bottom && left<=right)
        {
            for(int i=left;i<=right;i++)
            {
                res.add(arr[top][i]);
            }
        
        top++;
        for(int i=top;i<=bottom;i++)
            {
                res.add(arr[i][right]);
            }
        right--;
        if(top<=bottom)
        {
            for(int i=right;i>=left;i--)
            {
                res.add(arr[bottom][i]);
            }
            bottom--;
        }
        if(left<=right)
        {
            for(int i=bottom;i>=top;i--)
            {
                res.add(arr[i][left]);
            }
            left++;
        }
    }
        for(int i:res)
        {
            System.out.print(i+" ");
        }
    
}
}


