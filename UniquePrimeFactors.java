import java.util.*;
public class UniquePrimeFactors {
    public static void main(String[] args) {

        int n = 100;  
         Set<Integer> set = new LinkedHashSet<>();  
        while (n % 2 == 0) {
            set.add(2);
            n /= 2;
        }
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                set.add(i);
                n /= i;
            }
        }
        if (n > 2) {
            set.add(n);
        }

        System.out.println(set);
    }
}