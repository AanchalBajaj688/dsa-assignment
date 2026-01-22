public class SearchingAlgorithms{

    static int binarySearchIterative(int[] arr,int key){
        int low = 0,high = arr.length-1;
        while (low<=high){
            int mid = (low + high)/2;
            if (arr[mid]==key)
                return mid;
            else if (arr[mid]<key)
                low = mid + 1;
            else
                high = mid -1;
        }
        return -1;
    }

    static int binarySearchRecursive(int[] arr,int low,int high,int key){
        if (low>high)
            return -1;
        int mid = (low + high)/2;
        if (arr[mid]==key)
            return mid;
        else if (key<arr[mid])
            return binarySearchRecursive(arr,low,mid-1,key);
        else
            return binarySearchRecursive(arr,mid+1,high,key);
    }

    static int linearSearchRecursive(int[] arr, int index, int key) {
        if (index == arr.length)
            return -1;

        if (arr[index] == key)
            return index;

        return linearSearchRecursive(arr, index + 1, key);
    }

    static int findMin(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];

        int min = findMin(arr, index + 1);
        return Math.min(arr[index], min);
    }

    static int findMax(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];

        int max = findMax(arr, index + 1);
        return Math.max(arr[index], max);
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        // Binary Search Iterative (find 20)
        int index1 = binarySearchIterative(arr, 20);
        System.out.println("Iterative Binary Search (20): Index = " + index1);

        // Binary Search Recursive (find 25)
        int index2 = binarySearchRecursive(arr, 0, arr.length - 1, 25);
        System.out.println("Recursive Binary Search (25): Index = " + index2);

        // Recursive Linear Search (find 12)
        int index3 = linearSearchRecursive(arr, 0, 12);
        System.out.println("Recursive Linear Search (12): Index = " + index3);

        // Find Min & Max using recursion
        System.out.println("Minimum value: " + findMin(arr, 0));
        System.out.println("Maximum value: " + findMax(arr, 0));
    }



}
