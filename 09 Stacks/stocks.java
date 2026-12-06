import java.util.Stack;

public class stocks {
    public static void stockSpan(int[] stocks, int[] span) {
        Stack<Integer> st = new Stack<>();
        span[0] = 1; // No Comparision happens on first day 
        st.push(0);

        for(int i=1;i<stocks.length;i++) {
            int curr = stocks[i];
            while(!st.isEmpty() && curr > stocks[st.peek()]) {
                st.pop();
            }
            if(st.isEmpty()) {
                span[i] = i+1;
            } else {
                int prev = st.peek();
                span[i] = i-prev;
            }
            st.push(i);
        }
    }

    public static void main(String[] args) {
        int[] stocks = {197,192,190,199,201,205,190};
        int[] span = new int[stocks.length];
        stockSpan(stocks, span);
        for(int i=0;i<span.length;i++) {
            System.out.print(span[i]+" ");
        }
    }
}
