class Solution {
    public int minSubsets(int[] arr) {
        // code here
        HashMap<Integer, Integer> freq = new HashMap<>();
       int maxCount = 0;

       for (int x : arr) {
           freq.put(x, freq.getOrDefault(x, 0) + 1);
           maxCount = Math.max(maxCount, freq.get(x));
       }

       return maxCount;
    }
}