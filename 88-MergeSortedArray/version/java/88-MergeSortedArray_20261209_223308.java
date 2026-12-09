// Last updated: 09/12/2026, 22:33:08
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        int j = 0;
4        for(int k=m;k<m+n;k++){
5            nums1[k] = nums2[j];
6            j++;
7        }
8        if(nums1.length>0){
9            for(int i=0;i<nums1.length;i++){
10                for(int l=i+1;l<nums1.length;l++){
11                    if(nums1[i]>nums1[l]){
12                        int temp = nums1[i];
13                        nums1[i] = nums1[l];
14                        nums1[l] = temp;
15                    
16                    }
17
18                }
19            }
20        }
21        System.out.print(Arrays.toString(nums1));
22
23        
24    }
25}