import java.util.*;
public class method2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        checkEvenOrOdd(num);
        
        
    }
    static void checkEvenOrOdd(int num){
        if(num%2==0){
            System.out.println(num+"is an even number");
        }
        else{
            System.out.println(num+"is an odd number");
        }
   

    }
}
