class Solution {
    public int[] twoSum(int[] nums, int target) {
        int len= nums.length;
        int[] ans = new int[2];
        if(len>=2 && len<=Math.pow(10,4)){
            for(int i=0;i<len-1;i++){
                for(int j=i+1;j<len;j++){
                    if(nums[i]<=Math.pow(10,9) && nums[i]>=(-(Math.pow(10,9))) && nums[i]+nums[j]==target){
                        ans[0]=i;
                        ans[1]=j;
                        return ans;
                    }
                }
            }
        }
        return new int[0];
    }
}