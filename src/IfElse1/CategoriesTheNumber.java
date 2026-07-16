package IfElse1;

import java.util.Scanner;
//Problem Description
//
//Write a program to input a number(A) from user and print 1 if it is positive,
// -1 if it is negative, 0 if it's neither positive nor negative
public class CategoriesTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0){
            System.out.println("-1");
        }else if(n>0){
            System.out.println("1");
        }else{
            System.out.println("0");
        }
    }
}
