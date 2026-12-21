import java.util.ArrayList;

public class activity {
    public static void main(String[] args) {
        int[] st = {1,3,0,5,8,5};
        int[] et = {2,4,6,7,9,9};
        int max = 0; 
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(0);
        int lastEnd = 0;
        for(int i=0;i<et.length;i++) {
            if(st[i]>=lastEnd) {
                max++;
                ans.add(i);
                lastEnd = et[i];
            }
        }
        System.out.println("Max Activites : "+max);
        for(int i=0;i<ans.size();i++) {
            System.out.println("A"+ans.get(i));
        }
    }    
}
