class Solution {
    public int maximumWealth(int[][] accounts) {
        int temp=0,a=0;
        for(int i=0;i<accounts.length;i++){
            temp=0;
            for(int j=0;j<accounts[i].length;j++){
                temp+=accounts[i][j];
            }
            if(temp>a){
                a=temp;
            }
        }
        return a;
        
    }
}