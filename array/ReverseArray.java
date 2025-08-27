package array;
import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int size = sc.nextInt();
        System.out.println("Enter numbers "+size+ " to be reversed for Array(arr):");
        int[] arr= new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter numbers "+size+" to be reversed for Array(arr1):");
        int[]arr1=new int[size];
        for(int i=0;i<arr1.length;i++){
            arr1[i]=sc.nextInt();
        }
       int[] temp ;
       temp=arr;
       arr=arr1;
       arr1=temp;
       arrayrev(arr,arr1); 
    }
    static void arrayrev(int[]arr,int[]arr1){
        System.out.println("After Swapped:");
        for(Integer i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println("After Swapping:");
        for(Integer i : arr1){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
