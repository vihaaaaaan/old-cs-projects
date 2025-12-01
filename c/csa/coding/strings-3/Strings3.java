import java.util.ArrayList;

public class Strings3 {
  public String insertBefore (String a, String b, String c) {
    return a.subString(0,a.indexOf("c")-b.length())+b+a.subString(a.indexOf("c")-b.length());
  } 
}
