public class MeanMedian {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        int sum=0;
        for(int i:arr)
        {
            sum+=i;
        }
        double mean=sum/n;
        System.out.println("Mean="+mean);
        double median=0;
        if(arr.length%2==0)
        {
            median=(arr[n/2]+arr[n/2-1])/2.0;


        }
        else{
            median=arr[n/2];
        }
        System.out.println("Median="+median);
    }
    
}
