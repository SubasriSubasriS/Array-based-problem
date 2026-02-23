import java.util.*;
public class Max {
    public static void main(String args[]){
        int n=5;
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //maximum value
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("The maximum value in the array is: " + max);
        //minimum value
         int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println("The minimum value in the array is: " + min);
        //second largest
        int second=0;
        int max1=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max1){
                second=max1;
                max1=arr[i];
            }
            else if(arr[i]>max1 && arr[i]!=max1)
            {
                second=arr[i];
            }
        }
        System.out.println("The second largest element:");
        System.out.println(second);
        //reverse array
        int left=0;
        int right=arr.length-1;
        while(left<=right)
        {
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");   
        }
        //sorted or not
        Arrays.sort(arr);
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>arr[i-1])
            {
                System.out.println("Sorted element");
                return;
                
            }
        }
    } 
}
