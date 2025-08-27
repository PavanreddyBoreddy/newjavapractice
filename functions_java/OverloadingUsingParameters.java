public class OverloadingUsingParameters {
    public static void main(String[] args) {
        int a=5;
        int b=10;
        int c=15;
      int sum= add(a,b,c);
      System.out.println("Sum is:"+sum);
    }
    static int add(int a, int b){
        return a+b;
    }
    static int add(int a,int b,int c){
        return a+b+c;
    }
}
