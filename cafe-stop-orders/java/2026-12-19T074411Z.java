class Solution {
    public List<List<Integer>> listVisitOrders(int[] stops) {
        List<List<Integer>> result = new ArrayList<>(); 

        backtrack(stops, result, new ArrayList<>(), new HashSet<>());

        return result;
    }

    private void backtrack(int[] stops, List<List<Integer>> result, List<Integer> list, Set<Integer> set) {
        if (list.size() == stops.length)  {
            result.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < stops.length; i++) {
            if (set.contains(stops[i])) continue;
            set.add(stops[i]);
            list.add(stops[i]);
            backtrack(stops, result, list, set);
            list.remove(list.size() - 1);
            set.remove(stops[i]);
        }
    }
}
