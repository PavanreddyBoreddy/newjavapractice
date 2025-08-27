package array;

public class ReverseArra {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,7};
        reverse(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static void reverse(int [] arr){
        int low=0;
        int high=arr.length-1;
        while(low<high){
            int temp=arr[high];
            arr[high]=arr[low];
            arr[low]=temp;
            low++;
            high--;
        }
    }
}
