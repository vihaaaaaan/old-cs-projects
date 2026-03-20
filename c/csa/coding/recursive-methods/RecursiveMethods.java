public class RecursiveMethods {

  public int factorial(int n) {
    if (n == 0) {
      return 1;
    } else {
      return n * factorial(n - 1);
    }
  }

  public int fibonacci(int n) {
    if (n == 0) {
      return 0;
    } else if (n == 1) {
      return 1;
    } else {
      return fibonacci(n - 1) + fibonacci(n - 2);
    }
  }

  public int sumDigits(int n) {
    if (n == 0) {
      return 0;
    }
    return (n % 10) + sumDigits(n / 10);
  }

  public int power(int base, int exp) {
    if (exp == 0) {
      return 1;
    }
    return base * power(base, exp - 1);
  }

  public int countDigits(int n) {
    if (n < 10) {
      return 1;
    }
    return 1 + countDigits(n / 10);
  }

  public int gcd (int a, int b){
    if(b==0){
      return a;
    }
    return gcd(b, a%b);
  }
}
