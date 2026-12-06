class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int c = numChildren+1;
        int a = numAdults;
        int t = 0;
        while(numChildren > 0){
            int childC = 8;
            int adultC = 4;
            if(c < 8){
                adultC += 8 - c;
            }

            if(a < 4){
                childC += 4 - a;
            }
            // actual served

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