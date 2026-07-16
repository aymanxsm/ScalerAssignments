package Loop2;

import java.util.Scanner;

public class PrintFirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int last_digit = n%10;
        while(n>=10){
            n/=10;
        }
        int first_digit = n;
        System.out.println(last_digit);
        System.out.println(first_digit);
    }
}
