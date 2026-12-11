class Solution {
     HashMap<String,Integer> dp;
    // int uppermost =-1;
    public int height(int idx, ArrayList<ArrayList<Integer>> adj,int par){
        String k = idx+","+par;
        if (par != -1 && dp.containsKey(k)) {
                  return dp.get(k);
              }
        int ans =0;
        for(int nei: adj.get(idx)){
            if( nei!=par){
                
               ans = Math.max(ans,1+height(nei,adj,idx)); 
            }
        }
        if (par != -1) {
                    dp.put(k,ans);
                }
        return ans;
        
    }
    public int dia(int idx, ArrayList<ArrayList<Integer>> adj){
            int ans1 = -1;
            int ans2 = -1;
        // uppermost = idx;
        for(int nei : adj.get(idx)){
            int h = height(nei,adj,idx);
       
            if(ans1<h){
                ans2= ans1;
                ans1= h;
            }
            else if(ans2<h){
                ans2=h;
            }
         //    System.out.println(ans1+" "+ans2);
        }
        if(ans1!=-1 && ans2!=-1)
        return 2+ans1+ans2;
        else 
        return 1+ans1;
    }
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        // Code here
         dp = new HashMap<>();
        //  for(int[] r : dp)
        //  Arrays.fill(r,-1);
        int ans =0;
        for(int i = 0; i< adj.size();i++){
            ans =  Math.max(ans, dia(i,adj));
        }
        return ans;
        
    }
}