public class function_overloading {
    public static void main(String[] args) {
        int a=5;
        int b=20;
        product(a,b);
    }
    static void product(int a,int b){
        System.out.println(a*b);
    }
    static void product(){
        System.out.println(10*9);
    }
}
