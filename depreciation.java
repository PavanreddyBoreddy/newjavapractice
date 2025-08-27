import java.util.*;
public class depreciation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the  original cost of asset:");
        double cost = sc.nextDouble();
        System.out.println("Enter the slavage value:");
        double slavage = sc.nextDouble();
        System.out.println("Enter useful life (years):");
        int life = sc.nextInt();
        double depreciation_amount = cost - slavage;
        double depreciation_annual = (cost - slavage)/life;
        System.out.println("depreciation_amount is: "+depreciation_amount);
        System.out.println("depreciation_annual is: "+depreciation_annual);
    }
}
