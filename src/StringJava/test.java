//
//public class MyTest {
//    public void myMethod() {
//        // Your code goes here
//        int N = A.length;
//        int low = 0;
//        int high = N - 1;
//        while(low <=high){
//            int mid = low + (high - low) / 2;
//            if(A[mid]==B){
//                return mid;
//            }
//            if(A[low] <A[mid]){ // if B is in first part
//                if(A[low]<=B &&B <=A[mid]){
//                    high =mid -1;
//                }else{
//                    low =mid +1;
//                }
//            }else{ // if B is in second part
//                if(A[mid]<=B &&B <=A[high]){
//                    low =mid +1;
//                }else{
//                    high =mid -1;
//                }
//            }
//        }
//        return-1;
//    }
//}
//
