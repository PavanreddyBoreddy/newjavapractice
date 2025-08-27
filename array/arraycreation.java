package array;
import java.util.Scanner;

public class arraycreation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array= {1,2,3,4,5,6,7,8,9,10};
        array[6]=10;
      
        for(int i=0;i<array.length;i++){
            array[i]=sc.nextInt();
        }
        for(int i=0;i<array.length;i++){
            System.out.println(array[i]+" ");
        }
        System.out.println();
    }
    
}
