import java.util.ArrayList;

public class Strings3 {
  public String insertBefore (String a, String b, String c) {
    return a.substring(0,a.indexOf("c")-b.length())+b+a.substring(a.indexOf("c")-b.length());
  } 
}
