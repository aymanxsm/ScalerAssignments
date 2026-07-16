package IfElse2;
import java.util.*;
//Write a program to calculate the percentage (according to marks of a student) and grade (according to the percentage of a student). Five numbers(A, B, C, D & E) represent the marks of a student in 5 subjects which are out of 100. Print the percentage and the grade of the student.
//
//If percentage >= 90% : Grade A
//If percentage >= 80% but <90 : Grade B
//If percentage >= 70% but <80: Grade C
//If percentage >= 60% but <70: Grade D
//If percentage >= 40% but <60: Grade E
//If percentage < 40%: Grade F
//
//
//NOTE: You have to take the lowest integer of the percentage. E.g. 90.8% will be treated as 90%.
public class PercentageAndGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        int total = ((a+b+c+d+e)*100)/500;
        System.out.println(total);
        if(total>=90) System.out.println("A");
        else if(total>=80 && total<90) System.out.println("B");
        else if(total>=70 && total<80) System.out.println("C");
        else if(total>=60 && total<70) System.out.println("D");
        else if(total>=40 && total<60) System.out.println("E");
        else if(total<40) System.out.println("F");
    }
}
