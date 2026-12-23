import java.util.*;

public class coco {
    public static void main(String[] args) {
        // int n = 6;
        // int m = 4;
        Integer costH[] = { 2, 4, 1, 5, 6 }; // n-1
        Integer costV[] = { 4, 2, 1 }; // m-1
        Arrays.sort(costH, Collections.reverseOrder());
        Arrays.sort(costV, Collections.reverseOrder());
        int h = 0;
        int v = 0;
        int hp = 1;
        int vp = 1;
        int cost = 0;
        while (h < costH.length && v < costV.length) {
            if (costH[h] < costV[v]) {
                cost += costH[h] * vp;
                hp++;
                h++;
            } else {
                cost += costV[v] * hp;
                vp++;
                v++;
            }
        }
        while (h < costH.length) {
            cost += costH[h] * vp;
            hp++;
            h++;
        }
        while (v < costV.length) {
            cost += costV[v] * hp;
            vp++;
            v++;
        }
        System.out.println(cost);
    }
}
