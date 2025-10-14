import com.gigamonkeys.bhs.assignments.Numbers;

/*
 * Most of the methods you write here will need to use the Numbers class
 * imported above. It is just another class that you can use as a parameter type
 * as indicated by the instructions. For instance if you were told to write a
 * method named foo that takes a Numbers object and returns the sum of two
 * numbers returned by its nextNumber method you would write:
 *
 *   public int foo(Numbers numbers) {
 *     return numbers.nextNumber() + numbers.nextNumber();
 *   }
 *
 */

public class LoopIdioms {

  public int sum(int a, Numbers numbers) {
    int count = 0;
    for (int i = 0; i < a; i++) {
      count += numbers.nextNumber();
    }
    return count;
  }

  public double average(int n, Numbers numbers) {
    int count = 0;
    for (int i = 0; i < n; i++) {
      count += numbers.nextNumber();
    }
    return (double) count / n;
  }

  public double averageEvens(int n, Numbers numbers) {
    int sum = 0;
    int count = 0;
    int num = 0;
    for (int i = 0; i < n; i++) {
      num = numbers.nextNumber();
      if ((double) num % 2 == 0) {
        sum += num;
        count++;
      }
    }
    return (double) sum / count;
  }

  public double averageNEvens(int n, Numbers numbers) {
    int sum = 0;
    int count = 0;
    int num = 0;
    while (count != n) {
      num = numbers.nextNumber();
      if ((double) num % 2 == 0) {
        sum += num;
        count++;
      }
    }
    return (double) sum / n;
  }

  public boolean anyBiggerThan(int n, int limit, Numbers numbers) {
    for (int i = 0; i < n; i++) {
      if (numbers.nextNumber() > limit) {
        return true;
      }
    }
    return false;
  }

  public boolean allSmallerThan(int n, int limit, Numbers numbers) {
    for (int i = 0; i < n; i++) {
      if (numbers.nextNumber() >= limit) {
        return false;
      }
    }
    return true;
  }

  public int firstBiggerThan(int limit, Numbers numbers) {
    int num = 0;
    while (num <= limit) {
      num = numbers.nextNumber();
      if (num > limit) {}
    }
    return num;
  }
  public int indexOfFirstBiggerThan(int n, int limit, Numbers numbers){
    int count = 0;
    for (int i = 0; i<n; i++){
      count++;
      if (numbers.nextNumber()>limit){
        return count-1;
      }
    }
    return -1;
  }
  public int countOdds (int n, Numbers numbers) {
    int count = 0;
    int num = 0;
    for (int i=0; i<n; i++) {
      num = numbers.nextNumber();
      if(num%2.0!=0){
        count++;
      }
    }
    return count;
  }
  public int sumOfProducts(int n, int m, Numbers numbers) {
    int count = 0;
    for (int i = 0; i < n; i++) {
      int numN = numbers.nextNumber();
      for (int o = 0; o < m; o++) {
        count += (numN * numbers.nextNumber());
      }
    }
    return count;
  }

}
