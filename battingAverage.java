import java.util.*;
public class battingAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total No.Of Runs Scored:");
        int totalRuns = sc.nextInt();
        System.out.print("Enter total N0.Of times Out:");
        int totalOuts = sc.nextInt();
        if(totalOuts == 0){
            System.out.println("Batsman average: Not defined(not played)");
        }
        else{
            double average = (double) totalRuns/totalOuts;
            System.out.println("Batsman average is:"+String.format("%.2f",average));
        }
    }
}
