package IfElse1;
import java.util.Scanner;
//Problem Description
//
//
//Write a program to
// input two numbers(A & B) from user and print the maximum element among A & B.
public class MaxOfTwo {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a>b){
            System.out.println(a);
        }else{
            System.out.println(b);
        }
    }
}
