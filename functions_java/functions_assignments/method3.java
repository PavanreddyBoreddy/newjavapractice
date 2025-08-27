import java.util.*;
public class method3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age of a person");
        int age = sc.nextInt();
        votingTermsAndConditions(age);
    }
    static void votingTermsAndConditions(int age){
        if(age>=18){
            System.out.println("Eligiable for vote");
        } 
        else{
            System.out.println("Not eligiable for vote");
        }

    }
}
