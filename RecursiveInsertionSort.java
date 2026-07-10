
public class RecursiveInsertionSort {

    
    static void sort(int[] arr, int n) {

        // Base Case
        if (n <= 1) {
            return;
        }

        // Last element ko store karo
        int temp = arr[n - 1];

        // Array ka size ek kam samjho
        sort(arr, n - 1);

        // Last element ko sahi position par insert karo
        insert(arr, n - 2, temp);
    }

    // Insert Function
    static void insert(int[] arr, int index, int temp) {

        // Base Case
        if (index < 0 || arr[index] <= temp) {

            // Shift karke temp insert karo
            for (int i = arr.length - 1; i > index + 1; i--) {
                arr[i] = arr[i - 1];
            }

            arr[index + 1] = temp;
            return;
        }

        // Current value ko save karo
        int val = arr[index];

        // Right shift
        arr[index + 1] = val;

        // Recursive call
        insert(arr, index - 1, temp);
    }

    public static void main(String[] args) {

        int[] arr = {5, 1, 3, 2};

        sort(arr, arr.length);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}