package dsa.basic;

public class GCD {

    //TC = O(min(fNum,sNum))
    //SC = O(1)
    public int getGcdOfTwoPositiveNumbersNaive(int fNum, int sNum){
        int gcdIs = 1;
        if(fNum == 0)
            return gcdIs = sNum;
        else if (sNum == 0) {
            return gcdIs = fNum;
        }

        for(int i = Math.min(fNum,sNum); i>=1;i--){
            if(fNum%i==0 && sNum%i==0){
                gcdIs = i;
                break;
            }
        }
        return gcdIs;
    }

    public int getGcdOfTwoPositiveNumbersEucl(int fNum, int sNum){
        int gcdIs;
        int rem = 0;

        if(fNum == 0)
            return gcdIs = sNum;
        else if (sNum == 0) {
            return gcdIs = fNum;
        }

        int minNum = Math.min(fNum,sNum);
        int maxNum = Math.max(fNum,sNum);
        if(minNum != 0) {
            rem = maxNum % minNum;
            if (rem == 0)
                return gcdIs = minNum;
        }
        return getGcdOfTwoPositiveNumbersEucl(minNum, rem);
    }
}
