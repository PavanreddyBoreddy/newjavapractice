import java.util.*;
public class patterns1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many rows and columns:");
        int num = sc.nextInt();
        for(int i=1 ;i<=num;i++){
            //System.out.print("* ");
            for(int j=1;j<=num-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
            }
        }
    }

