import java.util.*;
public class rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the rectangle:");
        int l = sc.nextInt();
        System.out.println("Enter the width of the rectangle:");
        int w = sc.nextInt();
        int area = l*w;
        System.out.println("Area of triangle with length "+ l + " and width "+ w +" is:"+area);
    }
}
