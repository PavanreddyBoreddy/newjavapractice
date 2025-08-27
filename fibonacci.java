public class fibonacci {
    public static void main(String[] args) {
        int n= 0;
        int a = 2;
        int b= 7;
        int count =2;
        while(count<=2){
            System.out.print(n+", ");
            int temp = b;
            b=b+a;
            a=temp;
            count++;
        }
        System.out.println(b);

    }
}