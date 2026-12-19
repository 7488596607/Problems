class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean incr = true;
        boolean Decr = true;
        for(int i=0;i<nums.length-1;i++)
        {
           if(nums[i]>nums[i+1]){
           incr = false;
        }
      
           if(nums[i]<nums[i+1]){
           Decr = false;
        }
        }
        
    
    return incr || Decr ;
}
}