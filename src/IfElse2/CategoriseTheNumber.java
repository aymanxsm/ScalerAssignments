package IfElse2;
import java.util.*;
//Given the number N, Categorise the number according to following condition :
//1. Odd-Positive
//2. Odd-Negative
//3. Even-Positive
//4. Even-Negative
public class CategoriseTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%2!=0){
            if(n<0){
                System.out.println("Odd-Negative");
            }else{
                System.out.println("Odd-Positive");
            }
        }
        else if(n%2==0){
            if(n<0){
                System.out.println("Even-Negative");
            }else{
                System.out.println("Even-Positive");
            }
        }
    }
}
