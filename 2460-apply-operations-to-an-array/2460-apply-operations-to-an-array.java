class Solution {
    public int[] applyOperations(int[] nums) {
        for(int i=0; i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                nums[i]*=2;
                nums[i+1]=0;
            }
        }


//moves zeroes to end 
int lp=0;
int rp=0;

while(rp<nums.length){
    if(nums[rp]!=0){
        int temp=nums[lp];
        nums[lp]=nums[rp];
        nums[rp]=temp;
        lp++;
    }
    rp++;
}


return nums;


    }
}