public class pattern10 {
    public static void main(String[] args) {
        int n = 5;
        for(int i =1;i<=n;i++){
            for(int s=0;s<=n-i;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                //spacing after star is crucial int the below statement
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
