package Important_Notes;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListExample {

public static class Solution {

        public ArrayList<ArrayList<Integer>> solve(ArrayList<ArrayList<Integer>> A, ArrayList<ArrayList<Integer>> B) {
            int n = A.size();
            int m = A.get(0).size();

            ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                ans.add(new ArrayList<>());
                for (int j = 0; j < m; j++) {
                    ans.get(i).add(A.get(i).get(j) + B.get(i).get(j));
                }
            }
            return ans;
        }
    }


    public static void main(String[] args) {

        //create an instance of the class solution
        Solution solution = new Solution();

        //Defining A and B martix

        ArrayList<ArrayList<Integer>> A = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1, 2, 3)),
                        new ArrayList<>(Arrays.asList(4, 5, 6)),
                        new ArrayList<>(Arrays.asList(7, 8, 9))
                )
        );

        ArrayList<ArrayList<Integer>> B = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(9, 8, 7)),
                        new ArrayList<>(Arrays.asList(6, 5, 4)),
                        new ArrayList<>(Arrays.asList(3, 2, 1))

                )
        );

        //Get result of matrix addition
        ArrayList<ArrayList<Integer>> result = solution.solve(A, B);

        for (ArrayList<Integer> row : result) {
            System.out.println(row);
        }
    }
}
