import java.util.*;
public class method4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a:");
        int a = sc.nextInt();
        System.out.println("enter the value of b:");
        int b = sc.nextInt();
        sum(a,b);
    }
    static void sum(int a,int b){
       int SumOfNumbers = a+b;
       System.out.println("The sum is:"+SumOfNumbers);

    }
}
