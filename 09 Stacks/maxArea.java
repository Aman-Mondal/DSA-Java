import java.util.Stack;

public class maxArea {
    public static int maxarea(int[] arr) {
        int area = 0;
        int[] lt = new int[arr.length];
        int[] rt = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                rt[i] = arr.length;
            } else {
                rt[i] = st.peek();
            }
            st.push(i);
        }
        st = new Stack<>(); // Emptying the stack
        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                lt[i] = -1;
            } else {
                lt[i] = st.peek();
            }
            st.push(i);
        }
        for (int i = 0; i < arr.length; i++) {
            int ht = arr[i];
            int wt = rt[i] - lt[i] - 1;
            int curr = ht * wt;
            area = Math.max(area, curr);
        }
        return area;
    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            while (!st.isEmpty() && heights[st.peek()] > currHeight) {
                int height = heights[st.pop()];
                int width;
                if (st.isEmpty()) {
                    width = i;
                } else {
                    width = i - st.peek() - 1;
                }
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
            st.push(i);
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int[] ht = { 2, 13, 12, 5, 6, 3, 4 };
        System.out.println(maxarea(ht));
    }
}
