class Solution {
    public void helper(String s,List<String>ans, int n,int open,int close){
        if(s.length()==2*n){
            ans.add(s);
            return;
        }
        if(open<n){
            
            helper(s+"(",ans,n,open+1,close);
        }
        if(close<open){
            
            helper(s+")",ans,n,open,close+1);

        }
       
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        helper("", ans,n,0,0);
        return ans;
        
    }
}