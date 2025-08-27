import java.util.Arrays;
import java.util.Scanner;

public class rougharray {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter number " + (i + 1) + ":");
            arr[i] = sc.nextInt();
        }

        // Sort the array before binary search
        Arrays.sort(arr);

        System.out.println("Enter the element to search:");
        int tar = sc.nextInt();

        int res = found(arr, tar);

        if (res == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Found at index: " + res);
        }
    }

    static int found(int[] arr, int tar) {
        int low = 0;
        int high = arr.length - 1;
        int mid;

        while (low <= high) {
            mid = (low + high) / 2;

            if (arr[mid] == tar) {
                return mid;
            } else if (arr[mid] < tar) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; // Not found
    }
}
