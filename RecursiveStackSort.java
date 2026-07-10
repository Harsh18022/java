
import java.util.Stack;

public class RecursiveStackSort {

    static void sort(Stack<Integer> st) {

        // Base Case
        if (st.size() == 1) {
            return;
        }

        // Last element (Top)
        int temp = st.pop();

        // Sort remaining stack
        sort(st);

        // Insert at correct position
        insert(st, temp);
    }

    static void insert(Stack<Integer> st, int temp) {

        // Base Case
        if (st.isEmpty() || st.peek() <= temp) {
            st.push(temp);
            return;
        }

        // Save top element
        int val = st.pop();

        // Recursive call
        insert(st, temp);

        // Restore element
        st.push(val);
    }

    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(5);
        st.push(1);
        st.push(3);
        st.push(2);

        System.out.println("Original Stack : " + st);

        sort(st);

        System.out.println("Sorted Stack   : " + st);
    }
}