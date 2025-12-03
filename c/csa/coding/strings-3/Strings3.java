import java.util.ArrayList;

public class Strings3 {

  public String insertBefore(String a, String b, String c) {
    return a.substring(0, a.indexOf(c)) + b + a.substring(a.indexOf(c));
  }

  public String insertAfter(String a, String b, String c) {
    return (
      a.substring(0, a.indexOf(c) + c.length()) +
      b +
      a.substring(a.indexOf(c) + c.length())
    );
  }

  public String reverse(String a) {
    String b = "";
    for (int i = a.length(); i > 0; i--) {
      b += a.substring(i - 1, i);
    }
    return b;
  }

  public String despace(String a) {
    String b = "";
    for (int i = 0; i < a.length(); i++) {
      if (!(a.substring(i, i + 1).equals(" "))) {
        b += a.substring(i, i + 1);
      }
    }
    return b;
  }

  public String join(String[] a, String b) {
    String c = "";
    if (a.length == 0) {
      return c;
    } else {
      c = a[0];
      for (int i = 1; i < a.length; i++) {
        c += b + a[i];
      }
      return c;
    }
  }

  public boolean isSorted(String[] a) {
    for (int i = 0; i < a.length; i++) {
      if (i == a.length - 1) {
        return true;
      }
      if (a[i].compareTo(a[i + 1]) > 0) {
        return false;
      }
    }
    return true;
  }

  public String[] allSubstrings(String a) {
    String[] b = new String[(a.length() * (a.length() + 1)) / 2];
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
      for (int j = i; j < a.length(); j++) {
        b[count] = a.substring(i, j+1);
        count++;
      }
    }
    return b;
  }

  public boolean isDigit (String a) {
    String list = "0123456789";
    return list.contains(a);
  }
}
