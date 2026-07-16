package Loop1;
//Problem Description
//
//Write a program that takes a positive integer N as input from the user and prints all
// natural numbers from 1 to N, with each number followed by a space (including the last number)
import java.util.Scanner;

public class NaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println(i);
        }
    }
}
