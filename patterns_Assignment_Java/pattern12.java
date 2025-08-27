public class pattern12 {
    public static void main(String[] args) {
        int n=5;
        int i;
        int j;
        int s;
        for(i=1;i<=n;i++){
            for(s=1;s<=i-1;s++){
                System.out.print(" ");
            }
            for(j=1;j<=n-i+1;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
        for(i=1;i<=n;i++){
            for(s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            for(j=1;j<=i;j++){
                System.out.print(" *");
            }
            System.out.println();
        }

    }
}
