class Solution {
    public int trap(int[] height) {
        int trappedwater=0;
        //for left max boundry
        int  []leftmax= new int[height.length];
        leftmax[0]=height[0];
        for(int i=1;i<height.length;i++)
        {
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }
        //for right max boundry
        int n=height.length;
        int  []rightmax= new int[height.length];
        rightmax[height.length-1]=height[height.length-1];
        for(int i=n-2;i>=0;i--)
        {
            rightmax[i]=Math.max(height[i],rightmax[i+1]);
        }
        //loop for comparing leftmax and rightmax
        for(int i=0;i<n;i++)
        {
            int waterlevel=Math.min(leftmax[i],rightmax[i]);
             trappedwater = trappedwater + (waterlevel-height[i]);
        }
        return trappedwater;
    }
}