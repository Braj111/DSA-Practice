class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        // code here
        ArrayList<Integer> ends = new ArrayList<>();

                for (int x : arr) {
                    int low = 0, high = ends.size();
                    while (low < high) {
                        int mid = low + (high - low) / 2;

                        if (ends.get(mid) <= x)
                            low = mid + 1;
                        else
                            high = mid;
                    }

                    if (low == ends.size())
                        ends.add(x);
                    else
                        ends.set(low, x);
                }

                return ends.size();
    }
}