public class StringList {

  private String[] strings;
  private int size;

  public StringList(int size) {
    strings = new String[size];
  }

  public StringList() {
    strings = new String[10];
  }

  public int size() {
    return size;
  }

  public void add(String a) {
    if (size < strings.length) {
      strings[size] = a;
      size++;
    } else {
      String[] b = new String[size * 2];
      for (int i = 0; i < strings.length; i++) {
        b[i] = strings[i];
      }
      b[size] = a;
      strings = b;
      size++;
    }
  }

  public String get(int x) {
    if (x > -1 && x < size) {
      return strings[x];
    } else {
      throw new IndexOutOfBoundsException(x);
    }
  }

  public void set(int x, String b) {
    if (x > -1 && x < size) {
      strings[x] = b;
    } else {
      throw new IndexOutOfBoundsException(x);
    }
  }

  public String removeLast() {
    if (size != 0) {
            size--;
      return strings[size+1];

    } else {
      throw new IndexOutOfBoundsException();
    }
  }
}
