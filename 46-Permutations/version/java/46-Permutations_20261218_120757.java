// Last updated: 12/18/2026, 12:07:57 PM
1import java.util.*;
2
3class Solution {
4
5    public List<List<Integer>> permute(int[] nums) {
6
7        List<List<Integer>> result = new ArrayList<>();
8
9        List<Integer> current = new ArrayList<>();
10
11        boolean[] used = new boolean[nums.length];
12
13        backtrack(nums, current, used, result);
14
15        return result;
16    }
17
18    public void backtrack(int[] nums, List<Integer> current,
19                          boolean[] used,
20                          List<List<Integer>> result) {
21
22        if (current.size() == nums.length) {
23            result.add(new ArrayList<>(current));
24            return;
25        }
26
27        for (int i = 0; i < nums.length; i++) {
28
29            if (used[i]) {
30                continue;
31            }
32
33            current.add(nums[i]);
34            used[i] = true;
35
36            backtrack(nums, current, used, result);
37
38            current.remove(current.size() - 1);
39            used[i] = false;
40        }
41    }
42}