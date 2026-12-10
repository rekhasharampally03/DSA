class Solution {
    public void helper(String s,List<String>ans,int cost,int n ,int k){
        if(cost<=k && s.length()==n){
            ans.add(s);
            return;
        }
        helper(s+"0",ans,cost,n,k);
        if(s.length()==0||s.charAt(s.length()-1)!='1' && cost+s.length()<=k){
            helper(s+"1",ans,cost+s.length(),n,k);

        }
            
        
    }
    public List<String> generateValidStrings(int n, int k) {
        List<String> ans=new ArrayList<>();
        helper("",ans,0,n,k);
        return ans;
        
    }
}