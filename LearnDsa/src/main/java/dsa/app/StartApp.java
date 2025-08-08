package dsa.app;

import dsa.basic.BinaryToDecimal;
import dsa.basic.GCD;
import dsa.basic.PrimeNum;

public class StartApp {
    public static void main(String[] args) {
        GCD calcGcd = new GCD();
        BinaryToDecimal convBintoDec = new BinaryToDecimal();
        PrimeNum isNumPrime = new PrimeNum();
        System.out.println(calcGcd.getGcdOfTwoPositiveNumbersNaive(3300,123));
        System.out.println(calcGcd.getGcdOfTwoPositiveNumbersEucl(123,3300));
        System.out.println(convBintoDec.convertBinaryToDecimal("11001"));
        System.out.println(isNumPrime.isPrime(71));
        System.out.println(isNumPrime.isPrimeEratosthenes(111));
    }
}
