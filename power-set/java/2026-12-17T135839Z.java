class Solution {
    public List<List<Integer>> powerSet(int[] nums) {
    
        List<List<Integer>> result = new ArrayList<>();
        
        backtrack(nums, result, new ArrayList<>(), 0);
        
        return result;
    }
    
    private void backtrack(int[] nums, List<List<Integer>> result, List<Integer> list, int start) {
        if (start > nums.length) return;
    
        result.add(new ArrayList<>(list));
        
        for (int j = start; j < nums.length; j++) {
            list.add(nums[j]);
            backtrack(nums, result, list, j + 1);
            list.remove(list.size() - 1);
        }
    }
}
