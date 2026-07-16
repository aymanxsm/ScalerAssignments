package Arrays2D;
import java.util.*;

public class PrintWave {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> rows = new ArrayList<>();
            for(int j=0;j<n;j++){
                rows.add(sc.nextInt());
            }
            ans.add(rows);
        }
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<n;j++){
                    System.out.print(ans.get(i).get(j)+" ");
                }
            }else if(i%2!=0){
                for(int j=n-1;j>=0;j--){
                    System.out.print(ans.get(i).get(j)+" ");
                }
            }
        }
    }
}
