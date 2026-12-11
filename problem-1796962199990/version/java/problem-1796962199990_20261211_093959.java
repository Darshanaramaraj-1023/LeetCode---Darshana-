// Last updated: 12/11/2026, 9:39:59 AM
1
2class Solution {
3    public boolean repeatedSubstringPattern(String s) {
4        int n = s.length();
5        for (int len = 1; len <= n / 2; len++) {
6            if (n % len == 0) {
7                String sub = s.substring(0, len);
8                String result = "";
9                for (int i = 0; i < n / len; i++) {
10                    result = result + sub;
11                }
12                if (result.equals(s)) {
13                    return true;
14                }
15            }
16        }
17        return false;
18    }
19}
20