package ScannerPackage;

import java.util.Scanner;

/*Problem Description

Your younger brother is going to a modern school. In his school, there was a coding competition planned.
The pannel asked a question "Write a program which can perform the task - Add two numbers and divide them by a
third number and print the remainder".
You are a programmer and your brother asks you to write a code that helps him to check his approach.*/

public class ProblemWithYoungerBrother {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int sum = a + b;
        int ans = sum % c;
        System.out.println(ans);
    }
}
