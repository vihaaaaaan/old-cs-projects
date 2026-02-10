import java.util.ArrayList;

public class ArrayLists1 {

  public int sum(ArrayList<Integer> a) {
    int sum = 0;
    for (int num : a) {
      sum += num;
    }
    return sum;
  }

  public int countPigs(ArrayList<String> a) {
    int sum = 0;
    for (String t : a) {
      if (t.equals("pig")) {
        sum++;
      }
    }
    return sum;
  }

  public void replaceCats(ArrayList<String> a) {
    for (int i = 0; i < a.size(); i++) {
      if (a.get(i).equals("cat")) {
        a.set(i, "dog");
      }
    }
  }

  public void defrog(ArrayList<String> a) {
    for (int i = a.size() - 1; i >= 0; i--) {
      if (a.get(i).equals("frog")) {
        a.remove(i);
      }
    }
  }

  public String whichCameFirst(ArrayList<String> a) {
    int count = 0;
    int count1 = 0;
    for (int i = 0; i < a.size() - 1; i++) {
      if (a.get(i).equals("chicken") && a.get(i + 1).equals("egg")) {
        count++;
      }
    }
    for (int i = 0; i < a.size() - 1; i++) {
      if (a.get(i).equals("egg") && a.get(i + 1).equals("chicken")) {
        count1++;
      }
    }
    if (count > count1) {
      return "chicken";
    } else if (count1 > count) {
      return "egg";
    } else {
      return "Nobody knows!";
    }
  }
}
