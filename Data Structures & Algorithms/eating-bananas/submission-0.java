class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int n = piles.length;
        int left = 1;
        int right = piles[n-1];
        int k = right;
        while(left <= right){
            int mid = left + (right - left)/2;
            int time = 0;
            for(int i=0; i<n; i++){
                time += (piles[i] + mid - 1) / mid;
            }
            if(time > h){
                left = mid + 1;
            } else if(time <= h){
                k = Math.min(k,mid);
                right = mid - 1;
            }
        }
        return k;
    }
}
