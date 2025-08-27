package array;

public class SubArrays {
    public static void main(String[] args) {
        int [] arr={1,2,3};
        subarrys(arr);
    }
    static void subarrys(int[] arr){
        for(int i=0;i<arr.length;i++){
            for(int k=i;k<arr.length;k++){
                for(int j=i;j<=k;j++){
                    System.out.print(arr[j]+" ");
                }
            
            System.out.println();
            }
        }
    }
}
