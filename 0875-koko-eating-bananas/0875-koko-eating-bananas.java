class Solution {
    public boolean eatbananas(int h, int k, int[] piles){
        long totalHours = 0;
        for(int i=0; i<piles.length;i++){
            totalHours += (piles[i] +k -1)/k;
        }
        return totalHours <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int max =0;
        for(int i=0; i<piles.length; i++){
            if(piles[i] >max){
                max = piles[i];
            }
        }

        int low = 1;
        int high = max;

        while(low <= high){
            int mid = (low + high) /2;

            if(eatbananas(h,mid, piles)){
                high = mid -1;
            }else{
                low = mid +1;
            }
        }
        return low;
    }
}