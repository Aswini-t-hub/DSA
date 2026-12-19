class Solution {
    public int dominantIndex(int[] nums) {
        int max=0;
        int smax=-1;
        int index=-1;
        for(int i=0;i<nums.length;i++){
           if(nums[i]>max){
            smax=max;
            max=nums[i];
            index=i;
           }
           else if(nums[i]>smax){
            smax=nums[i];
           }
        }
        if(max>=smax*2){
            return index;
        }
        return -1;
    }
}