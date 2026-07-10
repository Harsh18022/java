
import java.util.Stack;


public class ReverseStack {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        System.out.println("Original Stack : " + st);

        reverse(st);

        System.out.println("Reversed Stack : " + st);
    }

    // Reverse Stack
    static void reverse(Stack<Integer> st) {

        // Base Case
        if (st.isEmpty()) {
            return;
        }

        // Top element save karo
        int temp = st.pop();

        // Remaining stack reverse karo
        reverse(st);

        // Temp ko bottom me insert karo
        insertAtBottom(st, temp);
    }

    // Insert element at bottom
    static void insertAtBottom(Stack<Integer> st, int temp) {

        // Base Case
        if (st.isEmpty()) {
            st.push(temp);
            return;
        }

        // Top save karo
        int val = st.pop();

        // Recursive call
        insertAtBottom(st, temp);

        // Restore element
        st.push(val);
    }

    
}