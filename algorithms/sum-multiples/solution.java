class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int n = nums.length;

        while (i<n){
            for (int j = i+1; j<n; j++){
                int temp = nums[i] + nums[j];
                if ( temp == target){
                    int [] out = {i,j};
                    return out ;
                }
            }
            i++;
        }


        
        return new int[]{};  
    }
}