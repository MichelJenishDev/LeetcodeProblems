class Solution {
    public int hIndex(int[] citations) {
        //TRY MY OWN O(N^2) APPROACH
        int n = citations.length;
        int hind = 0;
        for(int i=1;i<=n;i++){
             int pcount = 0;
             for(int j=0;j<citations.length;j++){
                  if(citations[j]- i >= 0 && citations[j]!=0) pcount++;
             }
             if( i <= pcount){
                 hind = Math.max(hind,i);
             }
        }
        return hind;
    }
}