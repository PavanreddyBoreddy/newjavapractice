package array.array_assignments;

public class array1 {
    public static void main(String[] args) {
        int [] nums = {0,2,1,5,3,4};
        int[] result=builArrays(nums);
        for(Integer i:result){
            System.out.print(i+" ");
        }
    }
    static int[] builArrays(int[]nums){
        int[] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i] = nums[nums[i]];
        }
        return ans;
    }
}
