package dsa.basic;

public class PrimeNum {
    //TC = O(n)
    //SC = O(1)
    //Naive Method
    public boolean isPrime(int num){
        boolean isPrime = true;
        int i = 2;
        while(i < num ){
            if(num % i ==0)
                isPrime = false;
            i++;
        }
        return isPrime;
    }

    //Sieve of Eratosthenes
//TC = O(sqrt(n))
    public boolean isPrimeEratosthenes(int num){
        boolean isPrime = true;
        int i = 2;
        while(i < (int)Math.sqrt(num) ){
            if(num % i ==0)
                isPrime = false;
            i++;
        }
        return isPrime;
    }
}
