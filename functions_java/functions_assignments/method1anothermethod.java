import java.util.*;
public class method1anothermethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a =sc.nextInt();
        System.out.println("Enter second number:");
        int b=sc.nextInt();
        System.out.println("Enter third number:");
        int c=sc.nextInt();
        MaximumOfThree(a,b,c);
        MinimumOfThree(a,b,c);


    }
    static void MaximumOfThree(int a,int b,int c){
        int max=a;
        if(b>max) max=b;
        if(c>max) max=c;
        System.out.println("Maximum among three is:"+max);
    }
    static void MinimumOfThree(int a,int b,int c){
        int min=a;
        if(b<a) min = b;
        if(c<a) min = c;
        System.out.println("Minimum among three is:"+min);
    }
}
