import java.util.*;
public class leader{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<n;i++)
        {   boolean c=true;
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]<=arr[j])
                    {
                        c=false;
                        break;
                    }
            }
                if(c==true)
                {
                al.add(arr[i]);
                }
        }
            System.out.println(al);
        }
    }