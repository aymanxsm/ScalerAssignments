package BasicJava;
import java.util.Scanner;
/*Problem Description
Given three numbers A, B and C. Add them and print the sum.*/

public class firstScannercode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int sum =  a + b + c;
        System.out.println(sum);
    }
}
