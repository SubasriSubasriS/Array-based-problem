public class Equilibrium {
    public static void main(String args[])
    {
        int arr[]={-7, 1, 5, 2, -4, 3, 6};
        int sum=0;
        for(int i:arr)
        {
            sum+=i;
        }
        int left=0;
        for(int i=0;i<arr.length;i++)
        {
            sum-=arr[i];
            if(left==sum)
            {
                System.out.println(i);
            }
            left+=arr[i];
        }

    }
    
}
