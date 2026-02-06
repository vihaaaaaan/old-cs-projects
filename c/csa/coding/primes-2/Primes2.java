/*
 * Recall that a number is prime if it is not divisible by any number other than
 * 1 and itself. 1 is not prime. Thus you can test whether a number greater than
 * 1 is prime by checking whether it is divisible by any smaller number greater
 * than one.
 *
 * Remember that you only need to check possible factors up to (but including)
 * the square root of the number since any factor larger than the square root
 * would have to be multiplied by some factor smaller than the square root to
 * get the number.
 *
 * Also note that you only really need to check whether the number is divisible
 * by the prime numbers less than or equal to the square root because if a
 * number is divisible by a composite number it is divisible by all of that
 * composite number's prime factors.
 */
import java.util.ArrayList;

public class Primes2 {

  public ArrayList<Integer> primes(int n) {
    // ArrayList<Integer> prime = new ArrayList<>();
    // int count = 0;
    // int nums = 0;
    // while (count < n) {
    //   if (isPrime(nums)) {
    //     prime.add(nums);
    //     count++;
    //     nums++;
    //   } else {
    //     nums++;
    //   }
    // }
    // return prime;
    return xfastPrimes(n);
  }

  public boolean isPrime(int a) {
    if (a <= 1) {
      return false;
    } else if (a == 2) {
      return true;
    }
    for (int i = 2; i < Math.sqrt(a) + 1; i++) {
      if (a % i == 0) {
        return false;
      }
    }
    return true;
  }

  public ArrayList<Integer> xfastPrimes(int n) {
    ArrayList<Integer> prime = new ArrayList<>();
    if (n == 0) {
      return prime;
    } else {
      prime.add(2);
    }
    int count = 1;
    int nums = 3;
    while (count < n) {
      if (fastIsPrime(nums, prime)) {
        prime.add(nums);
        count++;
        nums++;
      } else {
        nums++;
      }
    }
    return prime;
  }

  public boolean fastIsPrime(int a, ArrayList<Integer> b) {
    for (int i = 0; Math.pow(b.get(i),2)<a; i++) {
      if (a % b.get(i) == 0) {
        return false;
      }
    }
    return true;
  }
}





































































































.}