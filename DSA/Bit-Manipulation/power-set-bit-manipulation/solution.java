class Solution {
    public List<List<Integer>> powerSet(int[] nums) {
       int n=nums.length;
       List<List<Integer>>ans=new ArrayList<>();
       int count=(1<<n);
       for(int i=0;i<count;i++){
        List<Integer>subset=new ArrayList<>();
        for(int j=0;j<n;j++){
            if((i&(1<<j))!=0){
                subset.add(nums[j]);
            }
        }
        ans.add(subset);
       }
       return ans;
    }
}