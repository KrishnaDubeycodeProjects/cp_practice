package Leetcode.Contest.C;

class Solution {

    public long[] countStableSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;

        // Step 1: compute right[i] = furthest index of non-decreasing segment starting at i
        int[] right = new int[n];
        right[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1];
            } else {
                right[i] = i;
            }
        }

        // Step 2: prefix sums of right[i] and of indices i
        long[] prefRight = new long[n];
        long[] prefIdx = new long[n];
        long sumR = 0;
        long sumI = 0;
        for (int i = 0; i < n; ++i) {
            sumR += right[i];
            sumI += i;
            prefRight[i] = sumR;
            prefIdx[i] = sumI;
        }

        int q = queries.length;
        long[] ans = new long[q];

        for (int qi = 0; qi < q; ++qi) {
            int L = queries[qi][0];
            int R = queries[qi][1];

            int p = lowerBound(right, R);  // first index with right[p] >= R, or n

            long Si = rangeSum(prefIdx, L, R);  // sum of indices i from L to R

            long Smin;
            if (p > R) {
                // Case 1: all right[i] < R in [L, R]
                long sumRightRange = rangeSum(prefRight, L, R);
                Smin = sumRightRange;
            } else if (p <= L) {
                // Case 2: all right[i] >= R in [L, R]
                long len = R - L + 1L;
                Smin = len * R;
            } else {
                // Case 3: L < p <= R
                int leftEnd = p - 1;
                long sumRightLeft = rangeSum(prefRight, L, leftEnd);
                int cntRightPart = R - p + 1;
                Smin = sumRightLeft + (long) cntRightPart * R;
            }

            long len = R - L + 1L;
            long total = len - Si + Smin;
            ans[qi] = total;
        }

        return ans;
    }

    // Binary search: first index i with arr[i] >= target, or n if none.
    private int lowerBound(int[] arr, int target) {
        int n = arr.length;
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    // Range sum using prefix array: sum from L to R (both inclusive)
    private long rangeSum(long[] pref, int L, int R) {
        if (L > R) return 0L;
        if (L == 0) return pref[R];
        return pref[R] - pref[L - 1];
    }
}




//class Tree:
//def __init__(self, n):
//self.n = n
//self.a = [0] * (n + 2)
//def upd(self, i, v):
//        while i <= self.n:
//self.a[i] += v
//i += i & -i
//def qry(self, i):
//s = 0
//        while i > 0:
//s += self.a[i]
//i -= i & -i
//        return s
//
//class Solution:
//def countStableSubarrays(self, nums: List[int], queries: List[List[int]]) -> List[int]:
//n = len(nums)
//a = [0] * n
//a[0] = 1
//        for i in range(1, n):
//        if nums[i] >= nums[i - 1]:
//a[i] = a[i - 1] + 1
//        else:
//a[i] = 1
//t = [0] * n
//        for i in range(n):
//t[i] = i - a[i] + 1
//b = [[] for _ in range(n)]
//        for i in range(n):
//b[t[i]].append(i)
//q = len(queries)
//dp = [0] * q
//x = []
//        for i in range(q):
//l, r = queries[i]
//        x.append((l, r, i))
//        x.sort(reverse=True)
//f1 = Tree(n + 2)
//f2 = Tree(n + 2)
//f3 = Tree(n + 2)
//p = n - 1
//        for l, r, j in x:
//        while p >= l:
//        for k in b[p]:
//c = k + 1
//        f1.upd(c, a[k])
//                    f2.upd(c, k)
//                    f3.upd(c, 1)
//p -= 1
//s = r - l + 1
//s = s * (s + 1) // 2
//y = r + 1
//z = l
//        s1 = f1.qry(y) - f1.qry(z)
//s2 = f2.qry(y) - f2.qry(z)
//s3 = f3.qry(y) - f3.qry(z)
//dp[j] = s + s1 - s2 + s3 * l - s3
//        return dp


//
//class Solution {
//    public long countDistinct(long n) {
//        if (n <= 0) return 0;
//
//        char[] digits = Long.toString(n).toCharArray();
//        int len = digits.length;
//        long[][][] dp = new long[len][2][2];
//        for (long[][] arr1 : dp) {
//            for (long[] arr2 : arr1) {
//                Arrays.fill(arr2, -1);
//            }
//        }
//
//        return dfs(0, true, true, digits, dp);
//    }
//
//    private static long dfs(int pos, boolean limit, boolean lead, char[] digits, long[][][] dp) {
//        if (pos == digits.length) {
//            return lead ? 0 : 1;
//        }
//
//        if (dp[pos][limit ? 1 : 0][lead ? 1 : 0] != -1) {
//            return dp[pos][limit ? 1 : 0][lead ? 1 : 0];
//        }
//
//        long count = 0;
//        int upper = limit ? (digits[pos] - '0') : 9;
//
//        for (int d = 0; d <= upper; d++) {
//            boolean nextLimit = limit && (d == upper);
//            boolean nextLead = lead && (d == 0);
//
//            if (nextLead) {
//                count += dfs(pos + 1, nextLimit, nextLead, digits, dp);
//            } else {
//                if (d == 0) {
//                    continue;
//                } else {
//                    count += dfs(pos + 1, nextLimit, false, digits, dp);
//                }
//            }
//        }
//
//        dp[pos][limit ? 1 : 0][lead ? 1 : 0] = count;
//        return count;
//    }
//}



//class Solution:
//def countDistinct(self, n: int) -> int:
//@cache
//def dfs(i,st,bd):
//        if i==len(s):
//        return int(st>0)
//up = int(s[i]) if bd else 9
//res = 0
//        for x in range(1,up+1):
//res += dfs(i+1,1,bd and x==up)
//            if not st:
//res += dfs(i+1,0,0)
//            return res
//        s = str(n)
//        return dfs(0,0,1)