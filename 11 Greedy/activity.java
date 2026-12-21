import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class activity {
    public static void main(String[] args) {
        int[] st = {1,3,0,5,8,5};
        int[] et = {2,4,6,7,9,9};
        // If activities are not sorted then we have to sort it first
        int[][] activity = new int[st.length][3];
        for(int i=0;i<st.length;i++) {
            activity[i][0] = i;
            activity[i][1] = st[i];
            activity[i][2] = et[i];
        }
        Arrays.sort(activity, Comparator.comparingDouble(o -> o[2]));
        int max = 0; 
        ArrayList<Integer> ans = new ArrayList<>();
        max++;
        
        // Use when array is sorted
        // ans.add(0)
        // int lastEnd = 0;
        // for(int i=0;i<et.length;i++) {
        //     if(st[i]>=lastEnd) {
        //         max++;
        //         ans.add(i);
        //         lastEnd = et[i];
        //     }
        // }

        // Use when array is unsorted
        ans.add(activity[0][0]);
        int lastEnd = activity[0][2];
        for(int i=1;i<activity.length;i++) {
            if(activity[i][1]>=lastEnd) {
                max++;
                ans.add(activity[i][0]);
                lastEnd = activity[i][2];
            }
        }

        System.out.println("Max Activites : "+max);
        for(int i=0;i<ans.size();i++) {
            System.out.println("A"+ans.get(i));
        }
    }    
}
