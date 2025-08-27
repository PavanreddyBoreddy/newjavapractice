import java.util.*;
public class multiplyTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many tables to print:");
        int tables = sc.nextInt();
        for(int i=1;i<=tables;i++){
            for(int j=1;j<=10;j++){
                System.out.println(i+" * "+ j +" * "+ i*j);
              
            }
              System.out.println();
        }
    }
}
