package array.array_assignments;

public class selectionsort {
    public static void main(String[] args) {
        int[] arr={20,12,15,10,2};
        sort(arr);
        for(Integer i:arr){
            System.out.print(i+" ");
        }
    }
    static void sort(int[] arr){
        for(int i=0;i<arr.length;i++){
           int minimInd=i;
           for(int j=i;j<arr.length;j++){
            if(arr[j]<arr[minimInd]){
                minimInd=j;
            }
           }
           int temp=arr[i];
           arr[i]=arr[minimInd];
           arr[minimInd]=temp;

        }
    }
}
