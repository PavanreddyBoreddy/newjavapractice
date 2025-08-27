public class butterflypattern {
    public static void main(String[] args) {
        
 
        int n= 5;
        int i;
        int j;
        for( i =1;i<=n;i++){
          
            for( j=1;j<=i;j++){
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
    for( i =1;i<=n;i++){
      for(int p=1;p<=n-i;p++){
                System.out.print(" ");
            }
            for(int b= 1;b<=i;b++){
                System.out.print("*");
            }
            System.out.println();
 
        }
            for( i =1;i<=n;i++){
      for(int a=1;a<=i-1;a++){
                System.out.print(" ");
            }
            System.out.println();
 
        }
    }
       
    }

