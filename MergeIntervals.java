import java.util.*;

public class MergeIntervals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] in = new int[n][2];

        for(int i = 0; i < n; i++) {
            in[i][0] = sc.nextInt(); // start
            in[i][1] = sc.nextInt(); // end
        }
        Arrays.sort(in,(a,b)->a[0]-b[0]);
       List<int[]> res = new ArrayList<>();
       int s=in[0][0];
       int e=in[0][1];
       for(int i=1;i<n;i++)
    {
        int cs=in[i][0];
        int ce=in[i][1];
        if(cs<=e)
        {
            e=Math.max(e,ce);
        }
        else
        {
            res.add(new int[]{s,e});
            s=cs;
            e=ce;
        }

    }
    res.add(new int[]{s,e});
    for(int[] interval:res)
    {
        System.out.println(interval[0]+" "+interval[1]);
    }
    }
}
        

