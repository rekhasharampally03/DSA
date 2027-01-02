class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer>l=new TreeSet<>();
        int ans=-1;

        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(Character.isDigit(a)){
                l.add(a-'0');

            }
        }
        int index=l.size()-2;
        int count=0;
        if(l.size()>1){
            for(int x:l){
                if(count==index){
                    ans=x;
                    break;
                }
                count++;
                
            }

        }
        return ans;

    }
}