public class ArraysStringsCC {

  /*
   * Returns true if its argument is a single-character string and a vowel.
   */
  public boolean isVowel(String s) {
    return s.length() == 1 && "aeiou".indexOf(s.toLowerCase()) != -1;
  }

  /*
   * Returns true if its argument is a prime number.
   */
  public boolean isPrime(int n) {
    for (int d = 2; d <= Math.sqrt(n); d++) {
      if (n % d == 0) return false;
    }
    return n > 1;
  }

  public int countPrimes(int[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (isPrime(a[i])) {
        count++;
      }
    }
    return count;
  }

  public int countVowels(String a) {
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
      if (isVowel(a.substring(i, i + 1))) {
        count++;
      }
    }
    return count;
  }

  public int indexOfVowel(String a) {
    for (int i = 0; i < a.length(); i++) {
      if (isVowel(a.substring(i, i + 1))) {
        return i;
      }
    }
    return -1;
  }

  public String disemvowel(String a) {
    String b = "";
    for (int i = 0; i < a.length(); i++) {
      if (!(isVowel(a.substring(i, i + 1)))) {
        b += a.substring(i, i + 1);
      }
    }
    return b;
  }

  public int countStartsWithVowel(String[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (isVowel(a[i].substring(0, 1))) {
        count++;
      }
    }
    return count;
  }

  public int totalLength(String[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      count += a[i].length();
    }
    return count;
  }

  public int[] xs(String[] a) {
    int[] b = new int[a.length];
    for (int i = 0; i < a.length; i++) {
      int idx = -1;
      for (int j = 0; j < a[i].length(); j++) {
        if (idx == -1 && a[i].substring(j, j + 1).equals("x")) {
          idx = j;
        }
      }
      b[i] = idx;
    }
    return b;
  }

  public int countByLength(String[] a, int b) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i].length() == b) {
        count++;
      }
    }
    return count;
  }

  public String[] collectFourLetterWords(String[] a) {
    int count = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i].length() == 4) {
        count++;
      }
    }
    String[] b = new String[count];
    int stringcount = 0;
    for (int i = 0; i < a.length; i++) {
      if (a[i].length() == 4) {
        b[stringcount] = a[i];
        stringcount++;
      }
    }
    return b;
  }

  public String[] collectShouting(String[] a) {
    String[] b = new String[a.length];
    for (int i = 0; i < a.length; i++) {
      b[i] = a[i].toUpperCase();
    }
    return b;
  }

  public int hailstoneLength(int a) {
    int count = 0;
    while (a != 1) {
      if (a % 2 == 0) {
        a /= 2;
        count++;
      } else {
        a = 3 * a + 1;
        count++;
      }
    }
    return count + 1;
  }

  public int hailstoneMax(int a) {
    int max = a;
    while (a != 1) {
      if (a % 2 == 0) {
        a = a / 2;
      } else {
        a = 3 * a + 1;
      }
      max = Math.max(max, a);
    }
    return max;
  }

  public int[] hailstone(int a) {
    int[] b = new int[hailstoneLength(a)];
    b[0] = a;
    int count = 1;
    while (a != 1) {
      if (a % 2 == 0) {
        a /= 2;
        b[count] = a;
        count++;
      } else {
        a = 3 * a + 1;
        b[count] = a;
        count++;
      }
    }
    return b;
  }

  public int[] lengthHistogram(String[] a) {
    int[] b = new int[11];
    for (int i = 0; i < 10; i++) {
      b[i] = countByLength(a, i);
    }
    int count = 0;
    for (int j = 0; j < a.length; j++) {
      if (a[j].length() >= 10) {
        count++;
      }
    }
    b[10] = count;
    return b;
  }

  public void rotateLeft(String[] a) {
    if (a.length > 0) {
      String b = a[0];
      for (int i = 1; i < a.length; i++) {
        a[i - 1] = a[i];
      }
      a[a.length - 1] = b;
    }
  }

  public void rotateRight(String[] a) {
    if (a.length > 0) {
      String b = a[a.length - 1];
      for (int i = a.length-1; i >= 1; i--) {
        a[i] = a[i - 1];
      }
      a[0] = b;
    }
  }
}
