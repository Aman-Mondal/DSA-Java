import java.util.Stack;

public class duplicateParanthesis {
    public static boolean isDuplicate(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if(ch==')') {
                int count = 0;
                while(st.pop()!='(') {
                    count++;
                }
                if(count<1) {
                    return true;
                }
            } else {
                st.push(ch);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String exp = "((((a)+b)+(c)))";
        System.out.println(isDuplicate(exp));
    }
}
