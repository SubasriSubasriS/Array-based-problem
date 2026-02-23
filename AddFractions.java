import java.util.*;

public class AddFractions {
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numerator1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter denominator1: ");
        int den1 = sc.nextInt();

        System.out.print("Enter numerator2: ");
        int num2 = sc.nextInt();

        System.out.print("Enter denominator2: ");
        int den2 = sc.nextInt();
        int lcm = (den1 * den2) / gcd(den1, den2);

        int newNum1 = num1 * (lcm / den1);
        int newNum2 = num2 * (lcm / den2);

        int resultNum = newNum1 + newNum2;
        int resultDen = lcm;

        int common = gcd(resultNum, resultDen);
        resultNum /= common;
        resultDen /= common;

        System.out.println("Sum = " + resultNum + "/" + resultDen);

        sc.close();
    }
}

    