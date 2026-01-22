public class RecursionProblems {

    // 1. Factorial using recursion
    // Base Case: n == 1
    // Recursive Case: n * factorial(n - 1)
    static int factorial(int n) {
        if (n == 1)
            return 1;
        return n * factorial(n - 1);
    }

    // 2. Fibonacci using recursion
    // Base Case: n <= 1
    // Recursive Case: fib(n-1) + fib(n-2)
    static int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Sum of array elements using recursion
    // Base Case: index == arr.length
    // Recursive Case: arr[index] + sumArray(...)
    static int sumArray(int[] arr, int index) {
        if (index == arr.length)
            return 0;
        return arr[index] + sumArray(arr, index + 1);
    }

    // 4. Check if array is sorted using recursion
    // Base Case: index == arr.length - 1
    // Recursive Case: current <= next && recursive call
    static boolean isSorted(int[] arr, int index) {
        if (index == arr.length - 1)
            return true;
        return arr[index] <= arr[index + 1] && isSorted(arr, index + 1);
    }

    // 5. Find minimum element using recursion
    // Base Case: index == arr.length - 1
    // Recursive Case: min(current, recursive result)
    static int findMin(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];
        int min = findMin(arr, index + 1);
        return Math.min(arr[index], min);
    }

    // 6. Find maximum element using recursion
    // Base Case: index == arr.length - 1
    // Recursive Case: max(current, recursive result)
    static int findMax(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];
        int max = findMax(arr, index + 1);
        return Math.max(arr[index], max);
    }

    // 🔹 MAIN METHOD
    public static void main(String[] args) {

        // Factorial of 5
        System.out.println("Factorial of 5 = " + factorial(5));

        // Fibonacci at position 6
        System.out.println("Fibonacci at position 6 = " + fibonacci(6));

        // Sum of array elements
        int[] arr1 = {2, 4, 6, 8};
        System.out.println("Sum of array = " + sumArray(arr1, 0));

        // Check if array is sorted
        int[] arr2 = {3, 5, 7, 9};
        System.out.println("Is array sorted? " + isSorted(arr2, 0));

        // Find minimum and maximum
        System.out.println("Minimum element = " + findMin(arr1, 0));
        System.out.println("Maximum element = " + findMax(arr1, 0));
    }
}
