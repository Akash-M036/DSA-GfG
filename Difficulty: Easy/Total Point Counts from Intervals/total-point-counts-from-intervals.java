class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int[] ans = new int [n];
        for(int i =0; i< intervals.length;i++){
            int u = intervals[i][0];
            int v = intervals[i][1];
            int cnt = intervals[i][2];
            if(v+1<n){
                ans[v+1]+=-cnt;
                ans[u]+=cnt;
            }
            else{
                ans[u]+=cnt;
            }
        }
        for(int i =0; i< n;i++){
            if(i!=0)
            ans[i] = ans[i-1]+ans[i];
        }
        return ans;
    }
}