class Solution {
    public int[] twoSum(int[] nums, int target) {
          Map<Integer, Integer> solve = new HashMap<>();
       for( int i = 0; i < nums.length; i++ ){
        int root = target - nums[i]; 
      if(solve.containsKey(root) ) 
      return new int[] { solve.get(root), i}; 
        else solve.put(nums[i], i);
    }

    return new int[]{};
    }
}