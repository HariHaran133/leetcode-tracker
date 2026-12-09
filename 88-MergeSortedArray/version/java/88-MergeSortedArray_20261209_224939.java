// Last updated: 09/12/2026, 22:49:39
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3       /* int j = 0;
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
21        System.out.print(Arrays.toString(nums1));*/
22
23        int i = m-1;
24        int j = n-1;
25        int k = m+n-1;
26
27        while(j>=0){
28            if(i>=0 && nums1[i]>nums2[j]){
29                nums1[k] = nums1[i];
30                i--;
31            }
32            else{
33                nums1[k] = nums2[j];
34                j--;
35            }
36            k--;
37        }
38        System.out.print(Arrays.toString(nums1));
39
40        
41    }
42}