
public class DiagonalSum {
    public static void main(String[] args) {
        
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = a.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i][i];            
            sum += a[i][n-i-1];    
        }

        if (n % 2 == 1) {
            sum -= a[n/2][n/2];
        }

        System.out.println("Sum of Both Diagonals = " + sum);
    }
}
