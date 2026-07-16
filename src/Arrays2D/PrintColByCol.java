package Arrays2D;
import java.util.*;
//testing new input on the mac
public class PrintColByCol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> rows = new ArrayList<>();
            for(int j=0;j<m;j++){
                rows.add(sc.nextInt());
            }
            ans.add(rows);
        }
        for(int i=0;i<ans.get(0).size();i++){
            for(int j=0;j<ans.size();j++){
                System.out.print(ans.get(j).get(i)+" ");
            }
            System.out.println();
        }

    }
}
