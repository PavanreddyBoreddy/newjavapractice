import java.util.Scanner;
public class roughWork {
    public static void main(String[] args) {
     Scanner sk = new Scanner(System.in);
    System.out.println("Enter a number:");
    int num =sk.nextInt();
            int sum = 0;
            int last_digit;
    
 
        if(num>0){
        last_digit=num%10;
        sum=(sum*10)+last_digit;
        num=num/10;

    
        if(sum==num){      
    System.out.println(sum+"is palindrome");
}
else{
    System.out.println(num+"is not a palindrome");
}
  
}
}}
 

    

