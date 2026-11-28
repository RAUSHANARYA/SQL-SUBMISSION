class Solution {
     List<List<Integer>> ans = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target)
     {
        // use the differnce target - num[i] == 0 
        backtrack(0,candidates,target,new ArrayList<>());
        return ans;
    }
    private void backtrack(int i ,int[] nums, int target , List<Integer> curr )
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==nums.length || target<0)
        {
            return ;
        }
        //pick

        curr.add(nums[i]);
        backtrack(i,nums,target-nums[i],curr);

        curr.remove(curr.size()-1);
        backtrack(i+1,nums,target,curr);
    }
}