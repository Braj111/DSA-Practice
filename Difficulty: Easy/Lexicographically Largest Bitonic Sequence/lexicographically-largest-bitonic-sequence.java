class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if (n > (r - l) * 2 + 1) {
            return new int[] { -1 };
        }
        int decreasingCount = Math.min(n - 1, r - l + 1);
        int increasingCount = n - 1 - decreasingCount;

        ArrayList<Integer> resList = new ArrayList<>();
        while (increasingCount > 0) {
            resList.add(r - 1 - increasingCount);
            increasingCount--;
        }
        resList.add(r - 1);

        for (int i = r; i >= l && decreasingCount > 0;
             i--) {
            resList.add(i);
            decreasingCount--;
        }
        int[] res = new int[resList.size()];
        for (int i = 0; i < resList.size(); i++) {
            res[i] = resList.get(i);
        }
        return res;
    }
}