class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
         ArrayList<Integer> ans = new ArrayList<>();
         for(int i =0;i<presum.length;i++){
             if(i==0) ans.add(presum[i]);
             else
                ans.add(presum[i]-presum[i-1]);
         }
         return ans;
    }
}