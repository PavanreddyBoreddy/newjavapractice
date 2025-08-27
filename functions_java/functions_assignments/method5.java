import java.util.*;
public class method5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter thhe value of a:");
        int a = sc.nextInt();
        System.out.println("Enter the value of b:");
        int b = sc.nextInt();
        int product=multiplication(a,b);
        System.out.println("Product is:"+product);
    }
    static int multiplication(int a,int b){
        return a*b;
    }
}
