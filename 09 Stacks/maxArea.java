import java.util.Stack;

public class maxArea {
    public static int maxarea(int[] arr) {
        int area = 0;
        int[] lt = new int[arr.length];
        int[] rt = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=arr.length-1;i>=0;i--) {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                rt[i] = arr.length;
            } else {
                rt[i] = st.peek();
            }
            st.push(i);
        }
        st = new Stack<>(); //Emptying the stack
        for(int i=0;i<arr.length;i++) {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                lt[i] = -1;
            } else {
                lt[i] = st.peek();
            }
            st.push(i);
        }
        for(int i=0;i<arr.length;i++) {
            int ht = arr[i];
            int wt = rt[i]-lt[i]-1;
            int curr = ht*wt;
            area = Math.max(area, curr);
        }
        return area;
    }
    public static void main(String[] args) {
        int[] ht = {2,13,12,5,6,3,4};
        System.out.println(maxarea(ht));
    }
}
