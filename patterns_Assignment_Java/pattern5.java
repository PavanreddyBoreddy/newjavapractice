public class pattern5 {
    public static void main(String[] args) {
        int n= 9;
        int i;
        for( i =1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
           
            System.out.println();
        }
         for( i =1;i<=n;i++){
            
            for(int k=1;k<=n-i;k++){
                System.out.print("*");
            }
            System.out.println();
    }
}}
