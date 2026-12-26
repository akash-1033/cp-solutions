class Solution {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int[] arr : items1) {
            mp.put(arr[0], arr[1]);
        }
        for (int[] arr : items2) {
            mp.put(arr[0], mp.getOrDefault(arr[0], 0) + arr[1]);
        }
        List<List<Integer>> res = new ArrayList<>();
        mp.forEach((key, val) -> {
            List<Integer> ans = new ArrayList<>();
            ans.add(key);
            ans.add(val);
            res.add(ans);
        });
        Collections.sort(res, (a, b) -> Integer.compare(a.get(0), b.get(0)));
        return res;
    }
}
