package Loop2;
//Given a number N, Print all digits of number (from right to left) in new line.
//
//
//Problem Constraints
//
//-10000 <= N <= 10000
//
//
//Input Format
//
//Take N in single line
//
//
//Output Format
//
//Print Digits of Number in new line
//
//
//Example Input
//
//Input 1 :
//2001
//
//Input 2 :
//-6985
//
//
//Example Output
//
//Output 1 :
//1
//0
//0
//2
//
//Output 2 :
//5
//8
//9
//6
//
//
//Example Explanation
//
//Explanation 1 :
//N is 2001, digits from right to left are 1, 0, 0, 2.
//
//Explanation 2 :
//N is -6985, N is in negative but digits of Number from right to left are 5, 8, 9, 6.
import java.util.Scanner;
public class PrintAllDigits_FromRightToLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n==0){
            System.out.println(0);
        }
        if(n<0){
            n = n * -1;
        }
        while(n>0){
            int digit = n%10;
            System.out.println(digit);
            n/=10;
        }

    }
}
