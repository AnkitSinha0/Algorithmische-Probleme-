class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int c = numChildren+1;
        int a = numAdults;
        int t = 0;
        while(numChildren > 0){
          
            int childC = 8 + Math.max(0,4-a);
            int adultC = 4 + Math.max(0,8-c);
            

            int childS = Math.min(c,childC);
            int adultS = Math.min(a,adultC);

            c-=childS;
            a-=adultS;

            if(c == 0){
                return t;
            }
            t+=5;
        }
        return t;
    }
}