public class Strings {

  // Write methods here. They should be public but not static.

  public String firstCharacter(String a) {
    return a.substring(0, 1);
  }

  public String lastCharacter(String a) {
    return a.substring(a.length() - 1);
  }

  public String pair(String a, String b) {
    return a + " and " + b;
  }

  public boolean longerThan(String a, String b) {
    if (a.length() > b.length()) {
      return true;
    }
    return false;
  }

  public String upDown(String a) {
    return a.toUpperCase() + a.toLowerCase();
  }

  public boolean contains(String a, String b) {
    return (a.indexOf(b) > -1);
  }

  public String slug(String a, String b, String c) {
    return a.toLowerCase() + "-" + b.toLowerCase() + "-" + c.toLowerCase();
  }

  public String simplePigLatin(String a, int b) {
    return a.substring(b) + a.substring(0, b) + "ay";
  }

  public String capitalize(String a) {
    return (a.substring(0, 1).toUpperCase()) + a.substring(1).toLowerCase();
  }

  public String oneCharacter(String a, int b) {
    return a.substring(b, b + 1);
  }
  public String firstHalf (String a) {
    return a.substring(0, a.length()/2);
  }
  public String lastHalf (String a) {
    return a.substring(a.length()/2);
  }
  public String upTo (String a, String b){
    return a.substring(0,a.indexOf(b));
  }
  public String firstName (String a) {
    return a.substring(0,a.indexOf(" "));
  }
  public String lastName (String a) {
    return a.substring(a.indexOf(" ")+1);
  }
  public boolean startsWith (String a, String b) {
    if(a.indexOf(b)==0) {
      return true;
    }
    return false;
  }
  public boolean endsWith (String a, String b) {
    return a.substring(a.length()-b.length()).equals(b);
  }
  public String middle (String a) {
    return a.substring(a.length()/4,(int) ((double)a.length()/4*3));
  }
  public String upDownLastCharacter (String a) {
    return a.substring(a.length()-1).toUpperCase()+a.substring(a.length()-1).toLowerCase();
  }
  public String oneCharacterUpDown (String a, int b) {
    return a.substring(b,b+1).toUpperCase()+a.substring(b,b+1).toLowerCase();
  }
  public String firstAndLast (String a) {
    return a.substring(0,1)+a.substring(a.length()-1);
  }
  public String swapFrontAndBack (String a) {
    return lastHalf(a)+firstHalf(a);
  }
  public String capitalizeName (String a) {
    return capitalize(firstName(a))+" "+capitalize(lastName(a));
  }
  public String initials (String a) {
    return firstCharacter(firstName(a))+firstCharacter(lastName(a));
  }


}
