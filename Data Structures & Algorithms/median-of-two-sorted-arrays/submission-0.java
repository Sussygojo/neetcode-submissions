class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums2.length;
        int n = nums1.length;
        // total elements = m + n;
        // if total ele is odd then median is the middle element
        // and elements to the left and right wil be euqal whihc will be (m+n - 1)/2 
        // if tot is even then (m + n - 2)/ 2 is the elements to left and right;
        int total = m + n;
        int i = n - 1;
        int j = m - 1;
        int prev = 0, curr = 0;
        for(int k = 0; k <= total/2; k++){
            prev = curr;
            if(i >= 0 && (j < 0 || nums1[i] >= nums2[j])){
                curr = nums1[i];
                i--;
            } else {
                curr = nums2[j];
                j--;
            }
        }
        if(total % 2 == 1){
            return curr;
        }
        return (curr + prev)/2.0;
    }
}
