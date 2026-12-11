class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int start=1;
        int end=0,  max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,piles[i]);
            end=max;
        }
        while(start<=end){
       
            long hours=0;
            int mid=start+(end-start)/2;
             for(int i=0;i<n;i++){
            hours+=(piles[i]+mid-1)/mid;
             }
            
            if(hours>h){
                start=mid+1;

            }
            else{
                end=mid-1;
            }
           
        
        }
        return start;

        
    }
}
