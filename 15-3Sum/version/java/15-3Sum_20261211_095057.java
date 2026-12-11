// Last updated: 12/11/2026, 9:50:57 AM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>>res=new ArrayList<>();
4        int n=nums.length;
5        Arrays.sort(nums);
6        for(int i=0;i<n-2;i++){
7            if(i>0 && nums[i]==nums[i-1])continue;
8            int left=i+1;
9            int right=n-1;
10            while(left<right){
11                int sum=nums[i]+nums[left]+nums[right];
12                if(sum==0){
13                    res.add(Arrays.asList(nums[i],nums[left],nums[right]));
14                    while(left<right && nums[left]==nums[left+1]){
15                        left++;
16                    }
17                    while(left<right && nums[right]==nums[right-1]){
18                        right--;
19                    }
20                    left++;
21                    right--;
22                }
23                else if(sum>0){
24                    right--;
25                }
26                else{
27                    left++;
28                }
29            }
30        }
31        return res;
32    }
33}