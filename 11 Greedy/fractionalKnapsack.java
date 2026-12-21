import java.util.Arrays;
import java.util.Comparator;

public class fractionalKnapsack {
    public static void main() {
        int val[] = {60,100,120};
        int wt[] = {10,20,30};
        double[][] ratio = new double[val.length][2];
        for(int i=0;i<ratio.length;i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i]/(double)wt[i];
        }
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        int capacity = 15;
        int finalVal = 0;
        for(int i=ratio.length-1;i>=0;i--) {
            int idx = (int)ratio[i][0];
            if(capacity>=wt[idx]) {
                finalVal += val[idx];
                capacity -= wt[idx];
            } else {
                finalVal += (capacity * ratio[i][1]);
                capacity = 0;
                break;
            }
        }
        System.out.println("Final Value : "+ finalVal);
    }   
}