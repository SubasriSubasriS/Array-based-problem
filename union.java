import java.util.*;
public class union
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[n];
        ArrayList<Integer> al=new ArrayList<>();
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            arr1[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            arr2[i]=sc.nextInt();
        }
        /* 
        for(int i=0;i<n;i++)
        {
            hs.add(arr1[i]);
        }
        for(int i=0;i<n;i++)
        {
            hs.add(arr2[i]);
        }

        System.out.println(hs);
        */
        
       int temp[] = new int[2 * n];
       int i = 0, j = 0, k = 0;

        while (i < n && j < n) {

            if (arr1[i] == arr2[j]) {
                if (k == 0 || temp[k - 1] != arr1[i])
                    temp[k++] = arr1[i];
                i++;
                j++;
            }
            else if (arr1[i] < arr2[j]) {
                if (k == 0 || temp[k - 1] != arr1[i])
                    temp[k++] = arr1[i];
                i++;
            }
            else {
                if (k == 0 || temp[k - 1] != arr2[j])
                    temp[k++] = arr2[j];
                j++;
            }
        }
        while (i < n) {
            if (k == 0 || temp[k - 1] != arr1[i])
                temp[k++] = arr1[i];
            i++;
        }

        while (j < n) {
            if (k == 0 || temp[k - 1] != arr2[j])
                temp[k++] = arr2[j];
            j++;
        }
        for(int b=0;b<k;b++)
        {
            System.out.print(temp[b]+" ");
        }
    }
}