class Solution {
    public int[] shuffle(int[] nums, int n) {
        int c=0;
        int []num1=new int[n];
        int []num2=new int[n];
        int []num3=new int[nums.length];
        for(int i=0;i<n;i++)
        {
            num1[i]=nums[i];
            num2[i]=nums[i+n];
        }
             for (int i = 0; i < n; i++) {
            num3[2 * i] = num1[i];
            num3[2 * i + 1] = num2[i];
        }
        return num3;
    }
}