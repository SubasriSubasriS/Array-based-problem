import java.util.*;
public class missing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int b[]=new int[n-1];
        int sum1=0,sum2=0;
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
            sum1+=a[i];
        }
        for(int i=0;i<n-1;i++)
        {
            b[i]=sc.nextInt();
            sum2+=b[i];
        }
        System.out.println(sum1-sum2);

        
    }
    
}
