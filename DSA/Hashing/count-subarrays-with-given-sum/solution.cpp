class Solution{
public:
    int subarraySum(vector<int> &nums, int k){
        int n=nums.size();
        unordered_map<int,int>map;
        int cPrefixSum=0,subarrayCount=0;
        map[0]=1;
        for(int i=0;i<n;i++){
            cPrefixSum+=nums[i];
            int sumToRemove=cPrefixSum-k;
            subarrayCount+=map[sumToRemove];
            map[cPrefixSum]+=1;
        }
        return subarrayCount;
    }
};