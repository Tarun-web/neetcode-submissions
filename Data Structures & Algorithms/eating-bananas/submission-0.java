class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;

        int maxBananas = 0;
        for(int i=0; i<n; i++){
            maxBananas = Math.max(piles[i], maxBananas);
        }

        int s = 0, e = maxBananas;
        int k = Integer.MAX_VALUE;

        while(s <= e){
            int mid = s + (e-s)/2;

            int hours = 0;
            for(int i=0; i<n; i++){
                hours += Math.ceil((double) piles[i]/mid);
            }
            
            if(hours <= h){
                k = Math.min(k, mid);
                e = mid-1;
            }
            else{
                s = mid+1;
            }
        }
        return k;
    }
}
