import java.util.*;

public class minAbsDiff {
    public static void main(String[] args) {
        int[] A = {2,1,5,3};
        int[] B = {3,5,2,7};
        Arrays.sort(A);
        Arrays.sort(B);
        int minDiff = 0;
        for(int i=0;i<A.length;i++) {
            minDiff += Math.abs(A[i]-B[i]);
        }
        System.out.println(minDiff);
    }
}
