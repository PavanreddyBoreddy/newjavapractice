import java.util.*;
public class multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int multiplication ;
        System.out.println("Enter the value of a:");
        int a=sc.nextInt();
        System.out.println("Enter the value of b:");
        int b=sc.nextInt();
        multiplication = multiplynumbers(a,b);
        System.out.println("Product is:"+multiplication);
    }
    static int multiplynumbers(int a,int b){
         a=50;//here a value doesn't affect because it is call by value=value doesn't change which we are given in main function(meaning)
        return a*b;
    }
}
