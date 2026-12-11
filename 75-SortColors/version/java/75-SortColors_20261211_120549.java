// Last updated: 12/11/2026, 12:05:49 PM
1class Solution {
2    public void sortColors(int[] nums) {
3        int n=nums.length;
4        int low=0,mid=0,high=n-1;
5        while(mid<=high){
6            if(nums[mid]==0){
7                nums[mid]=nums[low];
8                nums[low]=0;
9                low++;
10                mid++;
11
12            }
13            else if(nums[mid]==1){
14                mid++;
15
16            }
17            else{
18                nums[mid]=nums[high];
19                nums[high]=2;
20                high--;
21
22            }
23        }
24    }
25}