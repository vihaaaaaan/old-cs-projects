public class StringRecursion {

  public int length(String a) {
    String b = a;
    if (a.isEmpty()) {
      return 0;
    } else {
      return 1 + length(a.substring(1));
    }
  }
  
}
