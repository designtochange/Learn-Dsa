package dsa.basic;

public class BinaryToDecimal {
    //TC = O(len(binaryStr) - 1)
    //SC = O(1)
    public int convertBinaryToDecimal(String binaryStr){
        int i = 0;
        int decimalNum = 0;
        while(i < binaryStr.length()){
            decimalNum += Character.getNumericValue(binaryStr.charAt(i)) * Math.pow(2, binaryStr.length() - 1 - i);
            i++;
        }
        return decimalNum;
    }
}
