import java.util.*;
public class isoceles_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of equal sides(a):");
        double a = sc.nextDouble();
        System.out.println("Enter the base of triangle(b):");
        double b = sc.nextDouble();
        double height = Math.sqrt(Math.pow(a, 2))-(Math.pow(b/2,2));
        double area = 0.5*b*height;
        System.out.println("Area of isoceles triangle is:"+area);
    }
}
