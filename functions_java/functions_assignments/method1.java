import java.util.*;
public class method1 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the first number:");
      int first = sc.nextInt();  
      System.out.println("Enter the second number:");
      int second = sc.nextInt();
      System.out.println("Enter third number:");
      int third = sc.nextInt();
      int max=maximum(first,second,third);
      int min=minimum(first,second,third);
      System.out.println("Maximum is:"+max);
      System.out.println("Minimum is:"+min);
    }
    static int maximum(int first,int second,int third){
        return Math.max(first,Math.max(second, third));
    }
    static int minimum(int first,int second,int third){
        return Math.min(first,Math.min(second,third));
    }
}
