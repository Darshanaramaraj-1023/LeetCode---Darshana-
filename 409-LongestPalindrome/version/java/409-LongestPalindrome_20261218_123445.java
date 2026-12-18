// Last updated: 12/18/2026, 12:34:45 PM
1class Solution {
2    public int longestPalindrome(String s) {
3
4        int[] count = new int[128];
5
6        for (int i = 0; i < s.length(); i++) {
7            count[s.charAt(i)]++;
8        }
9
10        int length = 0;
11        boolean oddFound = false;
12
13        for (int i = 0; i < 128; i++) {
14
15            if (count[i] % 2 == 0) {
16                length = length + count[i];
17            }
18            else {
19                length = length + count[i] - 1;
20                oddFound = true;
21            }
22        }
23
24        if (oddFound) {
25            length++;
26        }
27
28        return length;
29    }
30}