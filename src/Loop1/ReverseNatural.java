package Loop1;

import java.util.Scanner;
//Problem Description
//
//Write a program to print all Natural numbers from N to 1 where you have to take N as input from user
public class ReverseNatural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=n;i>=1;i--){
            System.out.println(i);
        }
    }
}
