class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        boolean[] arr=new boolean[n];
        int[] diff=new int[n+1];

        for(int i=n-1;i>=0;i--){
            if(lights[i]>0){
                int st=Math.max(0,i-lights[i]);
                int end=Math.min(n-1,i+lights[i]);
                diff[st]++;
                diff[end+1]--;
            }
        }
        int active=0;
        for(int i=0;i<=n;i++){
            active+=diff[i];
            if(active>0){
                arr[i]=true;
            }
        }
        int count=0;
        for(int i=n-1;i>=0;i--){
            if(!arr[i]){
                int pos=i-1;
                if(pos<0){
                    pos=i;
                }
                int st=Math.max(0,pos-1);
                int end=Math.min(n-1,pos+1);
                for(int j=st;j<=end;j++){
                    arr[j]=true;
                }
                count++;

            }
            
        }
        return count;

        
    }
}