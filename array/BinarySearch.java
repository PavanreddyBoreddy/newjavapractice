package array;

public class BinarySearch {
    public static void main(String[] args) {
        int [] arr = {1,3,5,7,9,11};
        int k = 3;
        int ind = search(arr,k);
        System.out.println(ind);
    }
    static int search(int arr[],int k){
        int low=0,high=arr.length-1,mid;
        while(low<=high){
            mid=(low+high)/2;
            if(arr[mid]==k){
                return mid;
            }
            else if(arr[mid]<k){
                low= mid+1;
            }
            else if(arr[mid]>k){
                high=mid-1;
            }
        }
        return -1;
    }
    
}
