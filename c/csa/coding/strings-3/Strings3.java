import java.util.ArrayList;

public class Strings3 {
  public String insertBefore (String a, String b, String c) {
    return a.substring(0,a.indexOf(c))+b+a.substring(a.indexOf(c));
  } 
  public String insertAfter (String a, String b, String c) {
    return a.substring(0,a.indexOf(c)+c.length())+b+a.substring(a.indexOf(c)+c.length());
  }
}
