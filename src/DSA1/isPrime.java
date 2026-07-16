package DSA1;

//Problem Description
//
//Given a number A. Return 1 if A is prime and return 0 if not.
//
//Note :
//The value of A can cross the range of Integer.
//
//
//Problem Constraints
//
//1 <= A <= 109
//
//
//Input Format
//
//The first argument is a single integer A.
//
//
//Output Format
//
//Return 1 if A is prime else return 0.
//
//
//Example Input
//
//Input 1:
//A = 5
//Input 2:
//
//A = 10

import java.util.Scanner;

public class isPrime {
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
            if(count==2){
                return 1;
            }
        }
        return 0;
    }
}
