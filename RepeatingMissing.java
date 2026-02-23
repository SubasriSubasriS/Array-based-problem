public class RepeatingMissing {
    public static void main(String args[])
    {
        int []arr={1,3,4,5,6,3};
        int n=arr.length;
       int freq[]=new int[n+1];
       for(int i:arr)
       {
        freq[i]++;
       }int m=0,r=0;
       for(int i=1;i<=n;i++)
       {
        if(freq[i]==0)
        {
            
        m=i;
    }
        if(freq[i]==2)
        {
            
        r=i;
    }
       }
       System.out.println("missing="+m);
       System.out.println("repeating="+r);
    }
}
