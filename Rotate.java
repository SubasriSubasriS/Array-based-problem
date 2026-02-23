import java.util.*;
public class Rotate {
    public static void rotate(int[] arr, int k) {
       int n=arr.length;
       rev(arr,0,k-1);
       rev(arr,k,n-1);
       rev(arr,0,n-1);
    }
    public static void rev(int []arr,int l,int r)
    {
        while(l<=r)
        {
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};/*
        ArrayList<Integer> list=new ArrayList<>();
        int k=2;

        for(int i:arr)
        {
            list.add(i);
        }
        Collections.rotate(list,k);//right
        System.out.println(list);
        Collections.rotate(list,-k);//lift
        System.out.println(list);
        Collections.reverse(list);
        System.out.println(list);*/
        int k=3;
        rotate(arr,k);
        System.out.println(Arrays.toString(arr));

    }
    
}
