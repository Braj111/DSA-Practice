class Solution {
    static final int MOD = 1000000007;
    public int findNthTerm(int n, int[] arr) {
        // code here
        int k = arr.length;
                LinkedList<Long> dq = new LinkedList<>();

                for (int val : arr)
                    dq.addLast((long)val);
                int old = 0;
                long pre = 1;

                for (int i = k; i <= n; i++) {
                    if (old == 0) {
                        ListIterator<Long> it = dq.listIterator(k);
                        long suffix = 1;

                        while (it.hasPrevious()) {
                            suffix = (suffix * it.previous()) % MOD;
                            it.set(suffix);
                        }

                        old = k;
                        pre = 1;
                    }
                    long term = (dq.getFirst() * pre) % MOD;
                    dq.removeFirst();
                    old--;
                    dq.addLast(term);
                    pre = (pre * term) % MOD;
                }

                return dq.getLast().intValue();
    }
}