import java.util.*;
public class averagemarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of subjects:");
        double subjects = sc.nextDouble();
        double total = 0;
        for(int i=1;i<=subjects;i++){
            System.out.println("Enter marks for subject: "+i);
            double marks = sc.nextDouble();
            total+=marks;
        }
        double average = total/subjects;
        System.out.println("The average is:"+String.format("%.2f",average));

    }
}
