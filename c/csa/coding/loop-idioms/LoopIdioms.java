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

  public int sum(int a, Numbers n) {
    int count = 0;
    for (int i = 0; i < a; i++) {
      count += n.nextNumber();
    }
    return count;
  }

  public double average(int a, Numbers n) {
    int count = 0;
    for (int i = 0; i < a; i++) {
      count += n.nextNumber();
    }
    return (double) count / a;
  }

  public double averageEvens(int a, Numbers n) {
    int count = 0;
    int countt = 0;
    int number = 0;
    for (int i = 0; i < a; i++) {
      number = n.nextNumber();
      if (number % 2 == 0) {
        count += number;
        countt++;
      }
    }
    return (double) count / countt;
  }

  public double averageNEvens(int a, Numbers n) {
    int count = 0;
    int countt = 0;
    int number = 0;
    while (countt < a) {
      number = n.nextNumber();
      if (number % 2 == 0) {
        count += number;
        countt++;
      }
    }
    return (double) count / a;
  }

  public boolean anyBiggerThan(int a, int limit, Numbers n) {
    int number = 0;
    for (int i = 0; i < a; i++) {
      number = n.nextNumber();
      if (number > limit) {
        return true;
      }
    }
    return false;
  }

  public boolean allSmallerThan(int a, int limit, Numbers n) {
    int number = 0;
    for (int i = 0; i < a; i++) {
      number = n.nextNumber();
      if (number > limit) {
        return false;
      }
    }
    return true;
  }

  public int firstBiggerThan(int limit, Numbers n) {
    int number = -1;
    while (number <= limit) {
      number = n.nextNumber();
      if (number > limit) {
        return number;
      }
    }
    return -1;
  }

  public int indexOfFirstBiggerThan(int a, int limit, Numbers n) {
    int count = 0;
    int number = -1;
    for (int i = 0; i < a; i++) {
      number = n.nextNumber();
      if (number > limit) {
        return count;
      }
      count++;
    }
    return -1;
  }

  public int countOdds(int a, Numbers n) {
    int countt = 0;
    int number = 0;
    for (int i = 0; i < a; i++) {
      number = n.nextNumber();
      if (number % 2 != 0) {
        countt++;
      }
    }
    return countt;
  }

  public int sumOfProducts(int n, int m, Numbers numbers) {
    int total = 0;
    int num1 = 0;
    int num2 = 0;
    for (int i = 0; i< n; i++) {
      num1 = numbers.nextNumber();
      for (int j = 0; j < m; j++) {
        num2 = numbers.nextNumber();
        total += (num1 * num2);
      }
    }
    return total;
  }
}
