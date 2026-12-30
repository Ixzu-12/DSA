class Solution {
    public int[] buildArray(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            if(nums[nums[i]]<n){
                arr[i]=nums[nums[i]];
            }
        }
        return arr;
        
    }
}