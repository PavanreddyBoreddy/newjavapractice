import java.util.*;
public class averageOfNnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how manny numbers(n):");
        double n = sc.nextDouble();
        double sum = 0;
        System.out.println("Enter "+n+" numbers:");
        for(int i=1;i<=n;i++){
            double num = sc.nextDouble();
            sum+=num;
            double average =sum/n;
        }
        double average =sum/n;
        System.out.println(average);
    }
}
