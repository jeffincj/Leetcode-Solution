class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) return findMedianSortedArrays(b, a);
        int m = a.length, n = b.length, lo = 0, hi = m;
        while (lo <= hi) {
            int i = (lo + hi) / 2, j = (m + n + 1) / 2 - i;
            int l1 = i == 0 ? Integer.MIN_VALUE : a[i - 1];
            int r1 = i == m ? Integer.MAX_VALUE : a[i];
            int l2 = j == 0 ? Integer.MIN_VALUE : b[j - 1];
            int r2 = j == n ? Integer.MAX_VALUE : b[j];
            if (l1 > r2) hi = i - 1;
            else if (l2 > r1) lo = i + 1;
            else return (m + n) % 2 == 1 ? Math.max(l1, l2) : (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
        }
        return 0;
    }
}
