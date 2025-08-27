import java.util.*;
public class cgpa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total no.of subjects");
        double subjects = sc.nextDouble();
        double total_gradepoints = 0;
        for(int i=1;i<=subjects;i++){
            System.out.println("Enter grade points for subect: "+i);
            double gradepoint = sc.nextDouble();
            total_gradepoints+=gradepoint;
        }
        double cgpa = total_gradepoints/subjects;
        System.out.println("The total CGPA is:"+String.format("%.2f",cgpa));
    }
}
