// Last updated: 12/11/2026, 9:39:30 AM
1
2class Solution {
3    public boolean repeatedSubstringPattern(String s) {
4
5        int n = s.length();
6
7        for (int len = 1; len <= n / 2; len++) {
8
9            if (n % len == 0) {
10
11                String sub = s.substring(0, len);
12
13                String result = "";
14
15                for (int i = 0; i < n / len; i++) {
16                    result = result + sub;
17                }
18
19                if (result.equals(s)) {
20                    return true;
21                }
22            }
23        }
24
25        return false;
26    }
27}
28