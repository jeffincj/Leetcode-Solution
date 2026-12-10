class Solution {
    public int majorityElement(int[] nums) {
        int num=nums[0];
        int c=1;
        for(int j=1;j<nums.length;j++){
            if(num==nums[j])c++;
            else c--;
            if(c==0){
                num=nums[j];
                c++;
            }
        }
        return num;
    }
}