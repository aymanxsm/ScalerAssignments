package DSA1;

import java.util.Scanner;
//Problem Description
//
//Given an integer A, you need to find the count of it's factors.
//
//Factor of a number is the number which divides it perfectly leaving no remainder.
//
//Example : 1, 2, 3, 6 are factors of 6
//
//
//Problem Constraints
//
//1 <= A <= 109
//
//
//Input Format
//
//First and only argument is an integer A.
//
//
//Output Format
//
//Return the count of factors of A.
//
//
//Example Input
//
//Input 1:
//5
//Input 2:
//10
//
//
//Example Output
//
//Output 1:
//2
//Output 2:
//4


public class CountFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = solve(n);
        System.out.println(result);
    }
    public static int solve(int A){
        int count = 0;
        for(int i=1;i*i<=A;i++){
            if(A%i==0){
                if(A==i*i){
                    count += 1;
                }else{
                    count += 2;
                }
            }
        }
        return count;
    }
}
