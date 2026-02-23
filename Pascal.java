import java.util.*;
public class Pascal {
    public static void main(String[] args) {
        int n=5;
        ArrayList<ArrayList<Integer>> pascal=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int c=1;
            ArrayList<Integer> row=new ArrayList<>();
            for(int j=0;j<=i;j++)
            {
            row.add(c);
                c=c*(i-j)/(j+1);
            }
            pascal.add(row);
        }
        System.out.println(pascal);
        /* 
        int arr[][]=new int[n][n];
        for(int i=0;i<n;i++)
        {
           
            for(int j=0;j<=i;j++)
            {
                arr[i][j]=pascal.get(i).get(j);
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int space = 0; space < n - i - 1; space++)
    {
        System.out.print(" ");
    }
            for(int j=0;j<=i;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
            */
        
    }
    
}
