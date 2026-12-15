class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length){
            return  findMedianSortedArrays(nums2,nums1);

        }
        int n=nums1.length;
        int m=nums2.length;
        int low=0;
        int high=n;
        while(low<=high){
            int i=low+(high-low)/2;
            int j=(m+n+1)/2-i;
            int Aleft=(i==0) ? Integer.MIN_VALUE:nums1[i-1];
            int Aright=(i==n) ? Integer.MAX_VALUE:nums1[i];
            int Bleft=(j==0) ? Integer.MIN_VALUE:nums2[j-1];
            int Bright=(j==m) ? Integer.MAX_VALUE:nums2[j];
            if(Aleft<=Bright && Bleft<=Aright){
                if((m+n)%2!=0){
                    return ((double)Math.max(Aleft,Bleft));
                }
                return ((double)Math.max(Aleft,Bleft)+Math.min(Aright,Bright))/2;
            }
        
        else if(Aleft>Bright){
            high=i-1;
        }
        else{
            low=i+1;
        }

    }
            return 0.0;

}
}
