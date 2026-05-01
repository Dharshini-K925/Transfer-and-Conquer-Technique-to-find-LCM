import java.util.Scanner;

public class LCMUsingEuclid {

    // Function to compute GCD using Euclid's Algorithm
    public static int gcd(int m, int n) {
        while (n != 0) {
            int temp = n;
            n = m % n;
            m = temp;
        }
        return m;
    }

    // Function to compute LCM
    public static int lcm(int m, int n) {
        return (m * n) / gcd(m, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int result = lcm(m, n);

        System.out.println("LCM = " + result);
    }
}
