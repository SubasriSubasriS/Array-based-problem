class Main {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 2, 10, 11};
        int k = 5;
        long count = 0;
        long len = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > k) {
                len++;
            } else {
                count += (len * (len + 1)) / 2;
                len = 0;
            }
        }
        count += (len * (len + 1)) / 2;
        System.out.println(count);
    }
}
