package Loop2;
import java.util.*;
//Problem Description
//
//You have a number N, you have to write a code to
// find odd digit sum and even digit sum from given number and print it.
//Example Output
//
//Output 1 :
//Sum of Odd Digit : 15
//Sum of Even Digit : 20
//
//Output 2 :
//Sum of Odd Digit : 6
//Sum of Even Digit : 18

public class SumOf_OddDigit_EvenDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int evensum = 0;
        int oddsum = 0;

        while(n>0){
            int digit = n%10;
            if(n%2==0){
                evensum += digit;
            }else if(n%2!=0){
                oddsum += digit;
            }
            n /= 10;
        }
        System.out.println("Sum of Odd Digit : "+ oddsum);
        System.out.println("Sum of Even Digit : " + evensum);
    }
}
