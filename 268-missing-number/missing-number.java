class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int totalSum=n*(n+1)/2;
        int actualSum = 0;
        for(int num:nums){
            actualSum+=num;

        }
        return totalSum-actualSum;
        
    }
    public static void main(String[]arg){
        int []nums={0,1,3};
        Solution obj=new Solution();
        System.out.print(obj.missingNumber(nums));
    }
}