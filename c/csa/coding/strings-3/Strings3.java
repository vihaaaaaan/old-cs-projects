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
        b[count] = a.substring(i, j + 1);
        count++;
      }
    }
    return b;
  }

  public boolean isDigit(String a) {
    String list = "0123456789";
    return list.contains(a);
  }

  public int[] numbers(String a) {
    int count = 0;
    int lastcomma = -1;
    int spacecount = 0;
    for (int i = 0; i < a.length(); i++) {
      if (a.substring(i, i + 1).equals(",")) {
        count++;
      }
    }
    int[] b = new int[count + 1];
    for (int j = 0; j < a.length(); j++) {
      if (a.substring(j, j + 1).equals(",")) {
        b[spacecount] = Integer.parseInt(a.substring(lastcomma + 1, j));
        lastcomma = j;
        spacecount++;
      }
    }
    b[spacecount] = Integer.parseInt(a.substring(lastcomma + 1));
    return b;
  }

  public String runLengthDecode(String a) {
    int count = 0;
    for (int c = 0; c < a.length(); c++) {
      if (isDigit(a.substring(c, c + 1))) {
        count += Integer.parseInt(a.substring(c, c + 1));
      }
    }
    String[] b = new String[count];
    int spacecount = 0;
    for (int i = 0; i < a.length(); i++) {
      if (isDigit(a.substring(i, i + 1))) {
        for (int j = 0; j < Integer.parseInt(a.substring(i, i + 1)); j++) {
          b[spacecount] = a.substring(j - 1, j);
        }
      }
    }
    return b;
  }
}
