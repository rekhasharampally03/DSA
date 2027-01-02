class Solution {
    public int secondHighest(String s) {
        //List<Integer>l=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;

        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(Character.isDigit(a)){
                int n=a-'0';
                if(n>max){
                    second=max;
                    max=n;
                }else if(n>second && n!=max){
                    second=n;
                }

            }
        }
        return second!=Integer.MIN_VALUE?second:-1;

    }
}