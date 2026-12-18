// Last updated: 12/18/2026, 12:19:17 PM
1class Solution {
2    public int findMin(int[] nums) {
3
4        int left = 0;
5        int right = nums.length - 1;
6
7        while (left < right) {
8
9            int mid = left + (right - left) / 2;
10
11            if (nums[mid] > nums[right]) {
12                left = mid + 1;
13            }
14            else {
15                right = mid;
16            }
17        }
18
19        return nums[left];
20    }
21}