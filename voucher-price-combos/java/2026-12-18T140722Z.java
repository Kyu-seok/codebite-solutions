class Solution {
    public List<List<Integer>> listVoucherSums(int[] prices, int voucher) {
        Arrays.sort(prices);
        
        List<List<Integer>> result = new ArrayList<>();
        
        backtrack(prices, result, new ArrayList<>(), voucher, 0);
        
        return result;
    }
    
    private void backtrack(int[] prices, List<List<Integer>> result, List<Integer> list, int rem, int start) {
        if (rem == 0) {
            result.add(new ArrayList<>(list));
            return;
        }
        
        for (int i = start; i < prices.length; i++) {
            if (rem < prices[i]) break;
            
            list.add(prices[i]);
            backtrack(prices, result, list, rem - prices[i], i);
            list.remove(list.size() - 1);
        }
    }
}
