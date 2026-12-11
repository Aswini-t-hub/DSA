class Solution {
    public int[] runningSum(int[] nums) {
       int temp=0;
       int d[]=new int[nums.length];
       for(int i=0;i<nums.length;i++){
        temp=nums[i]+temp;
        d[i]=temp;

       } 
       return d;
   
    }
}