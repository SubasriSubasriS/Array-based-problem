
class Main {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        int m=arr.length;
        int n=arr[0].length;
        for(int col=0;col<arr.length;col++)
        {
            int i=0;
            int j=col;
            while(i<m &&j>=0)
            {
                System.out.print(arr[i][j]);
                i++;
                j--;
            }
            
        }
        for(int row=1;row<arr.length;row++)
        {
            int i=row;
            int j=n-1;
            while(i<m &&j>=0)
            {
                System.out.print(arr[i][j]);
                i++;
                j--;
            }
            
        }
    }
}
