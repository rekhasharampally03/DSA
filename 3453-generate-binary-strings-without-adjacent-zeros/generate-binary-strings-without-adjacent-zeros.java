    class Solution {
        public void helper(String s,List<String>ans,int n){
            if(s.length()==n){
                ans.add(s);
                return;
            }
            helper(s+"1",ans,n);
            if(s.length()==0 || s.charAt(s.length()-1)!='0'){
                helper(s+"0",ans,n);
            }
            
            
                
            
        }
        public List<String> validStrings(int n) {
            List<String> ans=new ArrayList<>();
            helper("",ans,n);
            return ans;
            
        }
    }