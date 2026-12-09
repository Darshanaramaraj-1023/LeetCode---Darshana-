// Last updated: 12/9/2026, 10:13:16 AM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        List<Integer> list=new ArrayList<>();
4        Set<Integer> set=new HashSet<>();
5        for(int i:nums){
6            set.add(i);
7        }
8        for(int i=1;i<=nums.length;i++){
9            if(!set.contains(i)){
10                list.add(i);
11            }
12        }
13        return list;
14    }
15}