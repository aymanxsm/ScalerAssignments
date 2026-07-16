package Loop2;
import java.util.Scanner;
//Problem Description
//You take a number of test cases, denoted by T as input.For each test case,
// you should take integers N as input. Your task is to calculate and print the sum of the digits of the given number N.
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t>0){
            int n = sc.nextInt();
            int sum = 0;
            while(n>0){
                int digit = n%10;
                sum += digit;
                n /= 10;
            }
            t--;
            System.out.println(sum);
        }
    }
}
