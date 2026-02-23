public class linear {
    public static void main(String[] args) {
        int []arr={2,3,1,4,5,6,7};
        int n=arr.length;
        int pre[]=new int[n];
        int sum=0;
         pre[0]=arr[0];
       /*  for(int i=1;i<n;i++)
        {
            sum=pre[i-1]+arr[i];
            pre[i]=sum;
        
        }*/
       
       for(int i=0;i<n;i++)
       {
        sum=arr[i]+sum;
        pre[i]=sum;
       }
        for(int i:pre)
        {
            System.out.print(i+" ");
        }
        
    }
    
}
