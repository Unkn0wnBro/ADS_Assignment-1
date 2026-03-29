import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1: Sum of squares
        System.out.println("Sum of squares (n=4): " + sumOfSquares(4));

        // Task 2: Sum of array elements
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Sum of first 3 elements: " + sumArray(arr, 3));

        // Task 3: Sum of powers
        System.out.println("Sum of powers (b=4, n=3): " + sumOfPowers(4, 3));

        // Task 4: Reverse sequence
        System.out.println("Enter N followed by N integers to reverse:");
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            reverseSequence(n, scanner);
        }
    }

    /**
     * Task 1: Returns the sum of the squares of the first n positive integers.
     * Complexity: O(n)
     * Explanation: The function makes exactly n recursive calls, each performing
     * a constant time addition and multiplication.
     */
    public static int sumOfSquares(int n) {
        if (n <= 1) return n * n; // Base case
        return (n * n) + sumOfSquares(n - 1); // Recursive step
    }

    /**
     * Task 2: Returns the sum of the first n elements of an array.
     * Complexity: O(n)
     * Explanation: The recursion visits each of the first n elements once,
     * resulting in a linear time complexity relative to n.
     */
    public static int sumArray(int[] arr, int n) {
        if (n <= 0) return 0; // Base case
        return arr[n - 1] + sumArray(arr, n - 1); // Recursive step
    }

    /**
     * Task 3: Returns the sum of the first n powers of base b (b^0 + ... + b^n).
     * Complexity: O(n)
     * Explanation: The function recurses n times. Each level performs a power 
     * calculation and an addition.
     */
    public static int sumOfPowers(int b, int n) {
        if (n == 0) return 1; // Base case: b^0 = 1
        return (int) Math.pow(b, n) + sumOfPowers(b, n - 1); // Recursive step
    }

    /**
     * Task 4: Displays a sequence of N elements in reverse order without arrays or loops.
     * Complexity: O(N)
     * Explanation: Each of the N elements is read once and stored in the 
     * recursion stack, then printed as the stack unwinds.
     */
    public static void reverseSequence(int n, Scanner scanner) {
        if (n <= 0) return; // Base case
        int val = scanner.nextInt(); // Read input during recursion
        reverseSequence(n - 1, scanner); // Go deeper to read the next values
        System.out.print(val + " "); // Print after the recursive call (LIFO)
    }
}