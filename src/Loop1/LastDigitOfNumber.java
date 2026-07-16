package Loop1;

import java.util.Scanner;

//Given a number N, print the last digit of Number.
public class LastDigitOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int digit = n%10;
        System.out.println(digit);
    }
}
