package Arrays1D;

import java.util.ArrayList;
import java.util.Scanner;

public class SumTheArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            ans.add(sc.nextInt());
        }
        int sum = 0;
        for(int i=0;i<ans.size();i++){
            sum += ans.get(i);
        }
        System.out.println(sum);
    }
}
