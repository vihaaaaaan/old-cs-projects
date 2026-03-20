public class StringRecursion {

  public int length(String a) {
    String b = a;
    if (a.isEmpty()) {
      return 0;
    } else {
      return 1 + length(a.substring(1));
    }
  }

  public int countXs(String a) {
    if (!a.countains("x")) {
      return 0;
    }
    int count = 0;
    if (a.substring(0, 1).equals("x")) {
      count = 1;
    }
    return count + countXs(a.substring(1));
  }
}
