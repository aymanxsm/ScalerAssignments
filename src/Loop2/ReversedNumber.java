package Loop2;

import java.util.Scanner;

//Problem Description
//
//Given a number N, print reversed of N.
//
//Note : Create new reverse number, instead of printing number from right to left.
public class ReversedNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int rev = 0;
        if(n==0){
            System.out.println(0);
        }
        boolean isNegative = n<0;
        if(isNegative){
            n = -n;
        }
        while(n!=0){
            int digit = n%10;
            rev = rev * 10 + digit;
            n /= 10;
        }

        if(isNegative){
            rev = -rev;
        }
        System.out.println(rev);
    }
}
