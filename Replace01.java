public class Replace01
{
    public static void main(String args[])
    {
        int n=102030;
        int temp=n;
        int res=0;
        int p=1;
        while(n!=0)
        {
            int d=n%10;
            if(d==0)
            {
                d=1;
            }
            res=res+d*p;
            p*=10;
            n/=10;
        }
            System.out.println(res);
    }
}