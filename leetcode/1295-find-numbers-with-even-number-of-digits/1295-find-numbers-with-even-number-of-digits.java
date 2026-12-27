class Solution {
    public int findNumbers(int[] nums) {
        int n = nums.length;
        int max_count = 0 ;
        int count = 0 ;
        int j;
        for(int i = 0;i<n;i++){
             j = nums[i];
             count = 0;
            while(j>0){
                count++;
                j=j/10;
            }
            if(count%2 == 0 ){
               max_count++;
            }
        }
        return max_count;
    }
}