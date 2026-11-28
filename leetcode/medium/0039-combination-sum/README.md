# Combination Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of  **distinct**  integers `candidates` and a target integer `target`, return  *a list of all  **unique combinations**  of* `candidates` *where the chosen numbers sum to* `target` *.*  You may return the combinations in  **any order**.

The  **same**  number may be chosen from `candidates` an  **unlimited number of times**. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to `target` is less than `150` combinations for the given input.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [2,3,6,7], target = 7
Output: [[2,2,3],[7]]
Explanation:
2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
7 is a candidate, and 7 = 7.
These are the only two combinations.

```

 **Example 2:** 

```
Input: candidates = [2,3,5], target = 8
Output: [[2,2,2,2],[2,3,3],[3,5]]

```

 **Example 3:** 

```
Input: candidates = [2], target = 1
Output: []

```

 

 **Constraints:** 

- 1 <= candidates.length <= 30
- 2 <= candidates[i] <= 40
- All elements of candidates are distinct.
- 1 <= target <= 40

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 46.40%)  
**Memory:** 45 MB (beats 93.35%)  
**Submitted:** 2026-11-28T17:22:20.765Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum/)