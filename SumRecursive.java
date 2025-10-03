import java.util.Scanner;

public class SumRecursive {
    static int sum(int n) {
        if (n == 0) return 0;
        return n + sum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.close();

        System.out.println("Sum from 1 to " + n + " is: " + sum(n));
    }
}
