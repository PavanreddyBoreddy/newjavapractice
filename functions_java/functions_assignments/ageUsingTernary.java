import java.util.*;
public class ageUsingTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age of a person:");
        int age = sc.nextInt();
        String eligibile = (age>=18)?"eligibale for vote":"not eligibale for vote";
        System.out.println(eligibile);
    }
}
