class Solution {

public int search(int[] nums, int target) {
    int size = nums.length;

    int  low =0;
    int high =size-1;

    while(low <=high ){
      int middle = low +(high -low)/2;

      boolean isLeftHalfSorted = nums[low] <= nums[middle];
      
      if(nums[middle]== target){
        return middle;
      }

      if(isLeftHalfSorted){
       
        boolean isTargetWithinLeftRange = nums[low] <= target && nums[middle] >=target;
        if(isTargetWithinLeftRange){
          
          high = middle -1;
        }else {
       
          low = middle +1;
        }
      }else{
        
        boolean isTargetWithinRightRange = nums[middle] <= target && target <= nums[high ];
        if(isTargetWithinRightRange){
          
          low = middle +1;
        }else{   
          high = middle-1;
        }
      }
      
    }
    return -1;
  }
}