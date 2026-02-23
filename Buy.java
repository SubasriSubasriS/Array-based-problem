public class Buy {
    public static void main(String args[])
    {
        int p[]={7,1,5,3,6,4};
        int cost=0;
        int min=p[0];
        int max=0;
        for(int i=0;i<p.length;i++)
        {
            cost=p[i]-min;
            max=Math.max(cost, max);
            min=Math.min(min,p[i]);
        }
        System.out.println(max);
        /*c=7-0=7
        max=7;
        min=7;
        c=1-7=-6
        max=7;
        min=1;
        c=5-1=4
        max=7;
        min=1;
        c=3-1=2
        max=7;
        min=1;
        c=6-1=5
        max=7;
        min=1;
        c=4-1=3
        max=7;
        min=1;
        c=0-1=-1
        max=7;
        min=0;
        c=0-0=0
        max=7;
        min=0;
        
        */



    }
    
}
