import java.util.ArrayList;

public class ArrayLists {

  /*
   * Check whether a string is captitalized. You'll need this method for some of
   * the code you have to write.
   */
  public boolean isCapitalized(String s) {
    return s.equals(
      s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase()
    );
  }

  public ArrayList<String> yummy(int a) {
    ArrayList<String> b = new ArrayList<>();
    for (int i = 0; i < a; i++) {
      b.add("yum");
    }
    return b;
  }

  public ArrayList<String> shouty(ArrayList<String> a) {
    ArrayList<String> b = new ArrayList<>();
    for (int i = 0; i < a.size(); i++) {
      b.add(a.get(i).toUpperCase());
    }
    return b;
  }

  public void replaceEmpty(ArrayList<String> a) {
    for (int i = 0; i < a.size(); i++) {
      if (a.get(i).equals("")) {
        a.set(i, "EMPTY");
      }
    }
  }

  public int countCapitalized(ArrayList<String> a) {
    int count = 0;
    for (String b : a) {
      if (isCapitalized(b)) {
        count++;
      }
    }
    return count;
  }

  public String findFirstCapitalized(ArrayList<String> a) {
    for (String b : a) {
      if (isCapitalized(b)) {
        return b;
      }
    }
    return null;
  }

  public String findLastCapitalized(ArrayList<String> a) {
    for (int i = a.size() - 1; i >= 0; i--) {
      if (isCapitalized(a.get(i))) {
        return a.get(i);
      }
    }
    return null;
  }

  public ArrayList<String> justCapitalized(ArrayList<String> a) {
    ArrayList<String> b = new ArrayList<>();
    for (int i = 0; i < a.size(); i++) {
      if (isCapitalized(a.get(i))) {
        b.add(a.get(i));
      }
    }
    return b;
  }

  public void chickenFirst(ArrayList<String> a) {
    for (int i = a.size() - 1; i >= 0; i--) {
      if (a.get(i).equals("egg")) {
        a.add(i, "chicken");
      }
    }
  }

  public void removeEggs(ArrayList<String> a) {
    for (int i = a.size() - 1; i >= 0; i--) {
      if (a.get(i).equals("egg")) {
        a.remove(i);
      }
    }
  }

  public ArrayList<Integer> biggerSum(
    ArrayList<Integer> a,
    ArrayList<Integer> b
  ) {
    int counta = 0;
    int countb = 0;
    for (int c : a) {
      counta += c;
    }
    for (int d : b) {
      countb += d;
    }
    if (counta > countb) {
      return a;
    } else if (countb > counta) {
      return b;
    } else {
      return a;
    }
  }

  public void rewrite(ArrayList<String> a) {
    for (int i = a.size() - 1; i >= 0; i--) {
      if (a.get(i).equals("egg")) {
        a.set(i, "orange");
      }
      if (a.get(i).equals("bacon")) {
        a.set(i, "baloney");
      }
      if (a.get(i).equals("fruit cup")) {
        a.remove(i);
      }
      if (a.get(i).equals("chicken")) {
        a.add(i, "fried");
      }
      
    }
    for( int i = 0; i<a.size()-1; i++){
      if (a.get(i).equals("cheese")) {
        a.add(i+1 , "fondue");
      }
    }
  }

  public void actuallyEggFirst(ArrayList<String> a) {
    for (int i = a.size() - 1; i > 0; i--) {
      if (a.get(i).equals("egg") && a.get(i - 1).equals("chicken")) {
        a.set(i, "chicken");
        a.set(i - 1, "egg");
      }
    }
  }
}
