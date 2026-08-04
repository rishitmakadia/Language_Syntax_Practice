
public class SearchAlgo {
    public static void main(String[] args) {
        int nums[]={5,7,9,11};
        int target=11;

        System.out.println("Linear Search -> "+linearSearch(nums, target));
        System.out.println("Binary Search -> "+binarySearch(nums, target));
    }
    public static int linearSearch(int[] nums, int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static int binarySearch(int[] nums, int target){
        int low=0,high=nums.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target) {
                return mid;
            }else if(nums[mid]>target){
                high=mid-1;
            }else {
                low=mid+1;
            }
        }
        return -1;
    }
}