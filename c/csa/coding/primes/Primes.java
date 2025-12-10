/*
 * A number is prime if it is greater than one and not divisible by any number
 * other than 1 and itself. Note that 1 is not prime. Thus you can test whether
 * a number greater than 1 is prime by checking whether it is divisible by any
 * smaller number greater than one.
 */

public class Primes {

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

  public int numberOfPrimesBelow(int a) {
    int count = 0;
    for (int i = a - 1; i >= 0; i--) {
      if (isPrime(i)) {
        count++;
      }
    }
    return count;
  }

  public int numberOfTwinPrimePairsBelow(int a) {
    int count = 0;
    for (int i = a - 1; i >= 0; i--) {
      if (isPrime(i) && isPrime(i + 2)) {
        count++;
      }
    }
    return count;
  }

  public boolean isSuperPrime(int a) {
    int pri = numberOfPrimesBelow(a);
    if (isPrime(a) && isPrime(pri + 1)) {
      return true;
    } else {
      return false;
    }
  }
}
