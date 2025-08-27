import java.util.*;
public class circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.println("Enter the radius of circle: ");
            double r = sc.nextDouble();
            double area = Math.PI*Math.pow(r, 2);
            System.out.println("Area of triangle with radius"+ r + "is:"+area);
    }
}
