// Last updated: 12/9/2026, 10:21:45 AM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n = nums.length;
4        int x = n * (n + 1) / 2;
5        int actual = 0;
6        for (int num : nums) {
7            actual += num;
8        }
9        return x - actual;
10    }
11}